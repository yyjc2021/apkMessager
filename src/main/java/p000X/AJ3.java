package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.VideoEdits;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import java.io.File;
import java.util.List;

/* loaded from: classes5.dex */
public final class AJ3 implements InterfaceC164347m0 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C113775Vj A04;
    public final InterfaceC36410HRk A05;
    public final Context A06;
    public final FbUserSession A07;
    public final C148406vx A08;

    public AJ3(Context context, FbUserSession fbUserSession, C113775Vj c113775Vj, InterfaceC36410HRk interfaceC36410HRk) {
        C24750yX.A0G(c113775Vj, 3);
        this.A06 = context;
        this.A07 = fbUserSession;
        this.A04 = c113775Vj;
        this.A05 = interfaceC36410HRk;
        this.A01 = C273318u.A00(101085);
        this.A00 = AbstractC29061Hl.A00(context, fbUserSession, 65700);
        this.A03 = C273518x.A00(32774);
        C273418w.A0G(this.A01);
        this.A08 = new C148406vx(context);
        this.A02 = C273318u.A00(66038);
    }

    @Override // p000X.InterfaceC164347m0
    public String Azg() {
        return "TamVideoMessageSendBinder";
    }

    @Override // p000X.InterfaceC164347m0
    public boolean BVN(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        return interfaceC164647mX instanceof C113945We;
    }

    @Override // p000X.InterfaceC164347m0
    public void CvH(FbUserSession fbUserSession, ThreadKey threadKey, C51R c51r, InterfaceC164647mX interfaceC164647mX, String str, String str2, boolean z) throws Throwable {
        long jA00;
        VideoAttachment videoAttachment;
        MediaResource mediaResourceA02;
        int i;
        int i2;
        String strA01;
        Long lA0g;
        boolean zA0Q = C24750yX.A0Q(0, threadKey, interfaceC164647mX);
        C24750yX.A0G(fbUserSession, 3);
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        String str3 = abstractC187088rA.A09;
        if (str3 != null) {
            this.A04.A02(this.A06, threadKey, null, str3, false);
        }
        C113945We c113945We = interfaceC164647mX instanceof C113945We ? (C113945We) interfaceC164647mX : null;
        String str4 = abstractC187088rA.A0A;
        if (str4 == null || (lA0g = AbstractC18180ln.A0g(str4)) == null) {
            C273418w.A0G(this.A03);
            jA00 = AbstractC09130Jc.A00();
        } else {
            jA00 = lA0g.longValue();
        }
        if (c113945We == null || (videoAttachment = c113945We.A00) == null || (mediaResourceA02 = videoAttachment.A0E) == null) {
            throw AnonymousClass001.A0P(AbstractC93724aA.A00(905));
        }
        C143026mR c143026mR = (C143026mR) c113945We.B09(C1296468p.A00);
        Integer num = c143026mR != null ? c143026mR.A00 : null;
        Integer numValueOf = null;
        if (num != null) {
            int iIntValue = num.intValue();
            int i3 = 1;
            if (iIntValue == zA0Q) {
                i3 = 0;
            } else if (iIntValue != 2) {
                if (iIntValue == 3) {
                    numValueOf = 2;
                }
            }
            numValueOf = Integer.valueOf(i3);
        }
        Context context = this.A06;
        C0M4 c0m4 = this.A00.A00;
        C37781kC c37781kC = (C37781kC) c0m4.get();
        C24750yX.A0G(c37781kC, zA0Q ? 1 : 0);
        C148406vx c148406vx = this.A08;
        C24750yX.A0G(c148406vx, 5);
        Integer num2 = null;
        if (videoAttachment.A0L) {
            mediaResourceA02 = c148406vx.A02(mediaResourceA02, zA0Q);
        }
        new File(GRE.A02(context, mediaResourceA02)).exists();
        String str5 = mediaResourceA02.A0y;
        if (str5 == null) {
            str5 = "";
        }
        int iA00 = C0RE.A00(mediaResourceA02.A0H);
        if (iA00 == 90 || iA00 == 270) {
            i = videoAttachment.A06;
            i2 = videoAttachment.A03;
        } else {
            i = videoAttachment.A03;
            i2 = videoAttachment.A06;
        }
        Uri uri = mediaResourceA02.A0F;
        if (uri != null) {
            String.valueOf(uri);
        } else {
            GRE.A02(context, mediaResourceA02);
        }
        String strA03 = GRE.A03(uri);
        String strA012 = GM2.A01(mediaResourceA02.A0G, c37781kC);
        String strA013 = GM2.A01(uri, c37781kC);
        Uri uri2 = mediaResourceA02.A0E;
        if (uri2 == null) {
            strA01 = null;
        } else {
            strA01 = GM2.A01(uri2, c37781kC);
            if (strA01 != null) {
                num2 = mediaResourceA02.A0h;
            }
        }
        VideoEdits videoEditsA00 = GRE.A00(mediaResourceA02);
        GRE.A01(threadKey, numValueOf, false, videoAttachment.A0J);
        Integer numValueOf2 = Integer.valueOf(i);
        Integer numValueOf3 = Integer.valueOf(i2);
        Long lValueOf = Long.valueOf(videoAttachment.A09);
        Long lValueOf2 = Long.valueOf(videoAttachment.A07);
        String str6 = mediaResourceA02.A0s;
        List listA07 = C24750yX.A07(str6 != null ? str6 : "");
        List listA072 = C24750yX.A07(0);
        List listA1F = AbstractC16250gj.A1F(strA013);
        List listA1F2 = AbstractC16250gj.A1F(strA012);
        List listA1F3 = AbstractC16250gj.A1F(strA01);
        List listA1F4 = AbstractC16250gj.A1F(num2);
        List listA1F5 = AbstractC16250gj.A1F(Boolean.valueOf(mediaResourceA02.A18));
        List listA1F6 = AbstractC16250gj.A1F(Integer.valueOf(mediaResourceA02.A02));
        List listA1F7 = AbstractC16250gj.A1F(Integer.valueOf(mediaResourceA02.A01));
        int iHashCode = String.valueOf(jA00).hashCode();
        InterfaceC36410HRk interfaceC36410HRk = this.A05;
        if (interfaceC36410HRk != null) {
            AbstractC113835Vp.A00(interfaceC36410HRk, "SEND_MESSAGE_API_START", iHashCode);
        }
        if (str3 != null && videoEditsA00 != null) {
            ((C105094wT) C273418w.A0D(this.A02)).A06(str3, null, this.A04.A00(threadKey, false), 1166);
        }
        C37781kC c37781kC2 = (C37781kC) c0m4.get();
        long jA0x = threadKey.A0x();
        List listA073 = C24750yX.A07(4);
        List listA074 = C24750yX.A07(str5);
        List listA075 = C24750yX.A07(numValueOf2);
        List listA076 = C24750yX.A07(numValueOf3);
        List listA077 = C24750yX.A07(strA03);
        List listA078 = C24750yX.A07(numValueOf2);
        List listA079 = C24750yX.A07(numValueOf3);
        List listA0710 = C24750yX.A07(lValueOf);
        List listA0711 = C24750yX.A07(lValueOf2);
        List listA0712 = C24750yX.A07(null);
        List listA0713 = C24750yX.A07(null);
        List listA0714 = C24750yX.A07(null);
        List listA0715 = C24750yX.A07(null);
        String strA014 = C6EQ.A01(interfaceC164647mX);
        c37781kC2.A0G(null, new C35632Gwh(iHashCode, 4, this), strA014 != null ? C18O.A0c(strA014) : null, Long.valueOf(jA00), numValueOf, str3, str, str2, listA073, listA074, listA075, listA076, listA077, listA078, listA079, listA07, listA0710, listA0711, listA0712, listA072, listA0713, listA1F, listA1F2, listA1F3, listA1F4, listA1F5, listA1F6, listA1F7, listA0714, listA0715, jA0x, false);
    }
}
