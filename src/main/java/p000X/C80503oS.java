package p000X;

import com.facebook.common.build.BuildConstants;
import com.facebook.endtoend.EndToEnd;
import com.facebook.orca.R;
import com.facebook.proxygen.LigerSamplePolicy;

/* renamed from: X.3oS */
/* loaded from: classes3.dex */
public final class C80503oS {
    public C80493oR A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0007  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(String str) {
        String str2;
        C1P4 c1p4;
        C80413oI c80413oI;
        switch (str.hashCode()) {
            case 78445:
                if (str.equals("OOM")) {
                    if (C80473oP.A00().A03() != null) {
                        C80473oP.A00().A03();
                        return;
                    }
                } else if (!C80543oW.A00()) {
                    return;
                }
                C80493oR c80493oR = this.A00;
                int i = EndToEnd.A05() ? 0 : 1;
                C80853p2 c80853p2 = new C80853p2();
                c80853p2.A00.putInt("__VERSION_CODE", BuildConstants.A01());
                c1p4 = c80493oR.A00;
                if (c1p4 != null) {
                    C80473oP c80473oPA00 = C80473oP.A00();
                    synchronized (c80473oPA00) {
                        c80413oI = c80473oPA00.A0F;
                    }
                    c80413oI.A01("cant_schedule_upload_job", new String[0]);
                    return;
                }
                try {
                    C1P4.A01(c1p4, c80853p2, R.id._name_removed__res_0x7f0b0c1b, i, -1L, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, true);
                    return;
                } catch (RuntimeException e) {
                    C80473oP c80473oPA002 = C80473oP.A00();
                    synchronized (c80473oPA002) {
                        if (c80473oPA002.A04 == null) {
                            AbstractC11170Te.A02("MemoryManager.getMemoryDumpSoftErrorReporter", 850731505);
                            c80473oPA002.A04 = (G7X) c80473oPA002.A0K.get();
                            AbstractC11170Te.A00(1897581438);
                        }
                        c80473oPA002.A04.A00(AbstractC10760Rg.A0V("Error scheduling job with id ", R.id._name_removed__res_0x7f0b0c1b), e);
                        return;
                    }
                }
            case 2364291:
                str2 = "Leak";
                if (!str.equals(str2)) {
                }
                C80493oR c80493oR2 = this.A00;
                if (EndToEnd.A05()) {
                }
                C80853p2 c80853p22 = new C80853p2();
                c80853p22.A00.putInt("__VERSION_CODE", BuildConstants.A01());
                c1p4 = c80493oR2.A00;
                if (c1p4 != null) {
                }
                break;
            case 65793529:
                str2 = "Daily";
                if (!str.equals(str2)) {
                }
                C80493oR c80493oR22 = this.A00;
                if (EndToEnd.A05()) {
                }
                C80853p2 c80853p222 = new C80853p2();
                c80853p222.A00.putInt("__VERSION_CODE", BuildConstants.A01());
                c1p4 = c80493oR22.A00;
                if (c1p4 != null) {
                }
                break;
            case 65906227:
                str2 = "Debug";
                if (!str.equals(str2)) {
                }
                C80493oR c80493oR222 = this.A00;
                if (EndToEnd.A05()) {
                }
                C80853p2 c80853p2222 = new C80853p2();
                c80853p2222.A00.putInt("__VERSION_CODE", BuildConstants.A01());
                c1p4 = c80493oR222.A00;
                if (c1p4 != null) {
                }
                break;
        }
    }
}
