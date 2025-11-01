package p000X;

import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.StoryReplyMessageSendBinder;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class H61 implements InterfaceC44471KxD {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ AnonymousClass392 A04;
    public final /* synthetic */ StoryReplyMessageSendBinder A05;
    public final /* synthetic */ SendTamXMAMessageParams A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;

    public H61(FbUserSession fbUserSession, C273418w c273418w, AnonymousClass392 anonymousClass392, StoryReplyMessageSendBinder storyReplyMessageSendBinder, SendTamXMAMessageParams sendTamXMAMessageParams, String str, String str2, String str3, String str4, String str5, String str6, long j, long j2) {
        this.A05 = storyReplyMessageSendBinder;
        this.A02 = fbUserSession;
        this.A0C = str;
        this.A07 = str2;
        this.A04 = anonymousClass392;
        this.A01 = j;
        this.A00 = j2;
        this.A08 = str3;
        this.A06 = sendTamXMAMessageParams;
        this.A0B = str4;
        this.A09 = str5;
        this.A0A = str6;
        this.A03 = c273418w;
    }

    private final void A00(String str, Bitmap bitmap) throws JSONException {
        Number numberValueOf;
        Number numberValueOf2;
        String str2 = this.A0C;
        String str3 = this.A07;
        AnonymousClass392 anonymousClass392 = this.A04;
        String strA03 = null;
        ezp = null;
        EZP ezp = null;
        if (C18N.A1X(C1CO.A08(), 36317534785516195L)) {
            if (str2 != null && str2.length() != 0) {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                try {
                    jSONObjectA15.put(AbstractC93724aA.A00(1618), str2);
                } catch (JSONException unused) {
                }
                String strA00 = AbstractC56223RyW.A00(32);
                try {
                    if (str3 == null) {
                        AbstractC93734aB.A1Z(strA00, jSONObjectA15);
                    } else {
                        jSONObjectA15.put(strA00, str3);
                    }
                } catch (JSONException unused2) {
                }
                try {
                    jSONObjectA15.put(AbstractC93724aA.A00(1619), anonymousClass392.toString());
                } catch (JSONException unused3) {
                }
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                try {
                    jSONObjectA152.put("logging", jSONObjectA15);
                } catch (JSONException unused4) {
                }
                ezp = new EZP(AbstractC93724aA.A00(919), jSONObjectA152);
            }
            PiB piBValueOf = PiB.valueOf("SRIB");
            List listA07 = C24750yX.A07(FNB.A0d);
            C5QY c5qy = new C5QY();
            if (piBValueOf != null || ezp != null) {
                EZO ezo = new EZO();
                if (piBValueOf != null) {
                    ezo.A03(piBValueOf, "product_type");
                }
                if (ezp != null) {
                    try {
                        ezo.A00.put("product_extras", ezp.A00);
                    } catch (JSONException unused5) {
                    }
                }
                try {
                    AbstractC93734aB.A1O(c5qy, ezo.A00, "product_params");
                } catch (JSONException unused6) {
                }
            }
            strA03 = C24750yX.A03(EEM.A00(new C5QZ(), c5qy, ImmutableList.copyOf((Collection) AbstractC12100Xa.A0i(listA07))).A01);
        }
        C0M4 c0m4 = this.A03.A00;
        C37781kC c37781kC = (C37781kC) c0m4.get();
        long j = this.A01;
        long j2 = this.A00;
        String str4 = this.A08;
        SendTamXMAMessageParams sendTamXMAMessageParams = this.A06;
        int i = sendTamXMAMessageParams.A01;
        int i2 = sendTamXMAMessageParams.A00;
        String str5 = sendTamXMAMessageParams.A07;
        String str6 = sendTamXMAMessageParams.A09;
        Number number = sendTamXMAMessageParams.A05;
        String str7 = sendTamXMAMessageParams.A0F;
        String str8 = sendTamXMAMessageParams.A0H;
        String str9 = sendTamXMAMessageParams.A0I;
        String str10 = sendTamXMAMessageParams.A0L;
        Number number2 = sendTamXMAMessageParams.A03;
        Number number3 = sendTamXMAMessageParams.A04;
        String strA002 = GM2.A00(Bitmap.CompressFormat.JPEG, bitmap, (C37781kC) c0m4.get(), 100);
        if (strA002 == null) {
            strA002 = "";
        }
        if (bitmap != null) {
            numberValueOf = Integer.valueOf(bitmap.getHeight());
            numberValueOf2 = Integer.valueOf(bitmap.getWidth());
        } else {
            numberValueOf = null;
            numberValueOf2 = null;
        }
        String str11 = this.A0B;
        String str12 = this.A09;
        String str13 = this.A0A;
        c37781kC.A0L(null, number, number2, number3, numberValueOf, numberValueOf2, str13 != null ? AbstractC18180ln.A0g(str13) : null, str4, str5, str6, str7, str8, str9, str10, strA002, str, null, str11, str12, strA03, i, i2, j, j2);
    }

    @Override // p000X.InterfaceC44471KxD
    public void BQH(Throwable th) throws JSONException {
        C18960nH.A0N("StoryReplyMessageSendBinder", " Fail to fetch preview.", ECH.A10(null, th));
        A00("image/jpeg", null);
    }

    @Override // p000X.InterfaceC44471KxD
    public void BR2(Bitmap bitmap, C2D2 c2d2, String str) throws JSONException {
        C24750yX.A0I(bitmap, str);
        A00(str, bitmap);
    }
}
