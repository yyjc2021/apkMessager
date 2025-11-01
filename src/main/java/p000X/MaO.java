package p000X;

import com.facebook.account.twofac.protocol.CheckApprovedMachineMethod$ApprovalStatus;
import java.io.IOException;

/* loaded from: classes9.dex */
public abstract class MaO {
    public static CheckApprovedMachineMethod$ApprovalStatus A00(AbstractC78133k5 abstractC78133k5) throws IOException {
        try {
            CheckApprovedMachineMethod$ApprovalStatus checkApprovedMachineMethod$ApprovalStatus = new CheckApprovedMachineMethod$ApprovalStatus();
            if (abstractC78133k5.A19() != EnumC39391nP.A06) {
                abstractC78133k5.A2B();
                return null;
            }
            while (abstractC78133k5.A22() != EnumC39391nP.A02) {
                if ("approved".equals(AbstractC44810L6p.A0q(abstractC78133k5))) {
                    checkApprovedMachineMethod$ApprovalStatus.A00 = Boolean.valueOf(abstractC78133k5.A1S());
                }
                abstractC78133k5.A2B();
            }
            return checkApprovedMachineMethod$ApprovalStatus;
        } catch (Exception e) {
            throw AbstractC871143l.A01(e);
        }
    }
}
