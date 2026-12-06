import java.util.ArrayList;

public class MemberRegistry {

    private ArrayList<Member> members;

    public MemberRegistry() {
        members = new ArrayList<>();
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public Member getMember(String memberID) {
        for (Member member : members) {
            if (member.getMemberID().equals(memberID)) {
                return member;
            }
        }
        return null;
    }
}
