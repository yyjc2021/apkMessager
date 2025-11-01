package p000X;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* loaded from: classes10.dex */
public final class RC4 implements InterfaceC55959RtF {
    public InterfaceC56076RvQ A00;
    public C53540QNf A01;
    public C52702Pru A02;
    public C53733QZw A03;
    public QQI A04;
    public C54066QnY A05;
    public InterfaceC56004Ru8 A06;
    public InterfaceC55944Rsv A07;
    public String A08;
    public String A09;
    public Map A0A;

    @Override // p000X.InterfaceC55959RtF
    public synchronized void CSs(C53769Qah c53769Qah, float f) {
        this.A07.CMr(f);
    }

    @Override // p000X.InterfaceC55959RtF
    public synchronized void CbG(Exception exc) {
        this.A05.A08();
        this.A07.C4a(exc);
    }

    @Override // p000X.InterfaceC55959RtF
    public synchronized void Ccg(C52653Pr1 c52653Pr1) {
        this.A07.onSuccess(new QPc(PeU.A03, c52653Pr1, AnonymousClass001.A0t()));
    }

    @Override // p000X.InterfaceC55959RtF
    public void Ctm() {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0058 A[Catch: Pk7 -> 0x00bf, TryCatch #0 {Pk7 -> 0x00bf, blocks: (B:6:0x002d, B:9:0x0043, B:11:0x004b, B:12:0x004f, B:13:0x0054, B:15:0x0058, B:17:0x005e, B:19:0x0062, B:20:0x0064, B:22:0x006b, B:23:0x0082, B:31:0x00b5, B:33:0x00be, B:24:0x008e, B:32:0x00ba, B:25:0x0091, B:26:0x00a7, B:29:0x00ae, B:8:0x0037), top: B:37:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0091 A[Catch: Pk7 -> 0x00bf, TryCatch #0 {Pk7 -> 0x00bf, blocks: (B:6:0x002d, B:9:0x0043, B:11:0x004b, B:12:0x004f, B:13:0x0054, B:15:0x0058, B:17:0x005e, B:19:0x0062, B:20:0x0064, B:22:0x006b, B:23:0x0082, B:31:0x00b5, B:33:0x00be, B:24:0x008e, B:32:0x00ba, B:25:0x0091, B:26:0x00a7, B:29:0x00ae, B:8:0x0037), top: B:37:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0037 A[Catch: Pk7 -> 0x00bf, TryCatch #0 {Pk7 -> 0x00bf, blocks: (B:6:0x002d, B:9:0x0043, B:11:0x004b, B:12:0x004f, B:13:0x0054, B:15:0x0058, B:17:0x005e, B:19:0x0062, B:20:0x0064, B:22:0x006b, B:23:0x0082, B:31:0x00b5, B:33:0x00be, B:24:0x008e, B:32:0x00ba, B:25:0x0091, B:26:0x00a7, B:29:0x00ae, B:8:0x0037), top: B:37:0x002d }] */
    @Override // p000X.InterfaceC55959RtF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DJi() throws IOException {
        String str;
        String str2;
        String strA00;
        C52401Pmh c52401Pmh;
        C53769Qah c53769Qah;
        C53606QRl c53606QRl = new C53606QRl(this.A00, null, this.A0A);
        Q8G.A00(c53606QRl.A01, null, C18M.A00(1556), c53606QRl.A02, -1L);
        this.A07.onStart();
        C53733QZw c53733QZw = this.A03;
        if (c53733QZw == null || !"PHOTO".equals(c53733QZw.A0I)) {
            C53905QiL c53905QiL = AbstractC53316QBx.A00;
            String str3 = this.A09;
            C52702Pru c52702Pru = this.A02;
            c53905QiL.A02(c52702Pru, str3);
            c53905QiL.A03(c52702Pru, str3, null);
        } else {
            try {
                if (this.A04.A00.A05()) {
                }
            } catch (C52293Pk7 e) {
                CbG(e);
                return;
            }
        }
        QQI qqi = this.A04;
        EnumC52195Pfc enumC52195Pfc = qqi.A0W;
        if (enumC52195Pfc == EnumC52195Pfc.A05) {
            str = this.A08;
            str2 = "image/png";
        } else {
            if (enumC52195Pfc == EnumC52195Pfc.A02) {
                strA00 = "application/binary";
                c52401Pmh = qqi.A0X;
                if (c52401Pmh == null) {
                    C54044Qmv c54044Qmv = c52401Pmh.A00;
                    if (c54044Qmv == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    List listA0F = c54044Qmv.A0F(enumC52195Pfc == EnumC52195Pfc.A03 ? PfR.A02 : PfR.A05, 0);
                    if (listA0F == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    File file = ((C52891PvD) listA0F.get(0)).A04.A01;
                    AbstractC54086QoK.A08(file);
                    c53769Qah = new C53769Qah(PfG.A03, file, strA00, 0, -1L, 0L, -1L);
                } else {
                    File fileA0G = AnonymousClass001.A0G(this.A08);
                    long length = fileA0G.length();
                    c53769Qah = new C53769Qah(PfG.A03, fileA0G, strA00, 0, length, 0L, length);
                }
                C54066QnY c54066QnY = this.A05;
                c54066QnY.A0A();
                c54066QnY.A0B(c53769Qah);
                c54066QnY.A09();
            }
            str = this.A08;
            str2 = "video/mp4";
        }
        strA00 = C7VD.A00(str, str2, false);
        c52401Pmh = qqi.A0X;
        if (c52401Pmh == null) {
        }
        C54066QnY c54066QnY2 = this.A05;
        c54066QnY2.A0A();
        c54066QnY2.A0B(c53769Qah);
        c54066QnY2.A09();
    }

    @Override // p000X.InterfaceC55959RtF
    public void cancel() {
        synchronized (this) {
            this.A05.A08();
        }
        this.A07.BtM(new CancellationException("RawMediaUploadStrategy canceled by user"));
    }
}
