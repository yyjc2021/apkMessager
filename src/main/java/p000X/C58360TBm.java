package p000X;

import com.facebook.graphservice.interfaces.TreeSerializer;
import java.io.File;
import redex.C$StoreFenceHelper;

/* renamed from: X.TBm */
/* loaded from: classes11.dex */
public final class C58360TBm {
    public C57158ShC A00;
    public C57334SlY A01;

    public static final C58360TBm A00(Object obj) {
        C58360TBm c58360TBm = new C58360TBm();
        SB0 sb0 = (SB0) C1C7.A04((AnonymousClass473) obj, 163948);
        File fileA01 = sb0.A01.A01(sb0.A00, 2089273984);
        AbstractC272018e.A05(147627);
        C58361TBn c58361TBn = new C58361TBn(AbstractC58292T8d.A00);
        TreeSerializer treeSerializer = (TreeSerializer) AbstractC272018e.A05(69141);
        fileA01.mkdirs();
        C57158ShC c57158ShC = new C57158ShC();
        c57158ShC.A03 = AnonymousClass001.A0w();
        c57158ShC.A02 = fileA01;
        c57158ShC.A00 = c58361TBn;
        c57158ShC.A01 = treeSerializer;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c58360TBm.A00 = c57158ShC;
        C57334SlY c57334SlY = new C57334SlY();
        c57334SlY.A02 = AnonymousClass001.A0w();
        c57334SlY.A01 = AnonymousClass001.A0w();
        c57334SlY.A00 = c57158ShC;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c58360TBm.A01 = c57334SlY;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58360TBm;
    }
}
