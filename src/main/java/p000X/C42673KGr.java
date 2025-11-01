package p000X;

import android.content.Context;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.Sticker;
import java.util.ArrayList;

/* renamed from: X.KGr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42673KGr implements InterfaceC44608KzS {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C39196Iiu A01;

    public C42673KGr(Context context, C39196Iiu c39196Iiu) {
        this.A01 = c39196Iiu;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC44608KzS
    public void BfO() {
    }

    @Override // p000X.InterfaceC44608KzS
    public void BjD() {
        InterfaceC44608KzS interfaceC44608KzS = this.A01.A0I;
        if (interfaceC44608KzS != null) {
            interfaceC44608KzS.BjD();
        }
    }

    @Override // p000X.InterfaceC44608KzS
    public void CWW(Sticker sticker, int i) {
        C39196Iiu c39196Iiu = this.A01;
        InterfaceC44608KzS interfaceC44608KzS = c39196Iiu.A0I;
        if (interfaceC44608KzS != null) {
            interfaceC44608KzS.CWW(sticker, i);
            AbstractC93754aD.A14(this.A00);
            C39196Iiu.A08(c39196Iiu, sticker, i);
        }
    }

    @Override // p000X.InterfaceC44608KzS
    public void CWd(Sticker sticker, C5VY c5vy, String str, int i, boolean z) {
        C39196Iiu c39196Iiu = this.A01;
        InterfaceC44608KzS interfaceC44608KzS = c39196Iiu.A0I;
        if (interfaceC44608KzS != null) {
            interfaceC44608KzS.CWd(sticker, c5vy, str, i, c39196Iiu.A0Z);
        }
    }

    @Override // p000X.InterfaceC44608KzS
    public void CWf(Sticker sticker, String str, int i) {
        Long lA0g;
        C39196Iiu c39196Iiu = this.A01;
        if (c39196Iiu.A0I != null) {
            C41954JsP c41954JsP = (C41954JsP) C273418w.A0D(c39196Iiu.A09);
            ArrayList arrayListA0V = c39196Iiu.A0N.A0V();
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA04 = C273418w.A04(c41954JsP.A05);
            String str2 = c41954JsP.A00;
            if (str2 != null) {
                C40593JKj c40593JKj = (C40593JKj) C273418w.A0D(c41954JsP.A02);
                Integer num = C0RG.A01;
                String str3 = str == null ? "" : str;
                Integer numA01 = C41954JsP.A01(sticker);
                EnumC39761IuU enumC39761IuU = EnumC39761IuU.A02;
                String strA00 = sticker.A00();
                long jLongValue = (strA00 == null || (lA0g = AbstractC18180ln.A0g(strA00)) == null) ? 0L : lA0g.longValue();
                boolean zA02 = C41954JsP.A02(c41954JsP);
                int size = arrayListA0V.size();
                C273418w.A0G(c41954JsP.A04);
                boolean zA00 = C174048Ar.A00(sticker);
                C24750yX.A0G(fbUserSessionA04, 0);
                AbstractC22360AkL.A1N(num, numA01);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40593JKj.A00), C18M.A00(1003));
                C37671Huk c37671Huk = new C37671Huk();
                AbstractC42029Ju9.A04(c37671Huk, enumC39761IuU);
                AbstractC42029Ju9.A07(c37671Huk, numA01, i, jLongValue);
                AbstractC36437HSs.A1M(c37671Huk, zA02);
                AbstractC36438HSt.A1G(c37671Huk, size);
                c37671Huk.A07("sticker_template_name", null);
                c37671Huk.A07("search_query", str3);
                c37671Huk.A03("is_instant_avatar_sticker", Boolean.valueOf(zA00));
                if (AbstractC36436HSr.A1Y(c37671Huk, c62112rgA0A, "sticker_id", null)) {
                    AbstractC42029Ju9.A03(c37671Huk, c62112rgA0A, num, str2);
                    c62112rgA0A.Beo();
                }
            }
            InterfaceC44608KzS interfaceC44608KzS = c39196Iiu.A0I;
            if (interfaceC44608KzS != null) {
                interfaceC44608KzS.CWf(sticker, str, i);
            }
        }
    }

    @Override // p000X.InterfaceC44608KzS
    public void CWn(Sticker sticker, C5VY c5vy, Boolean bool, String str, String str2, int i) {
        Long lA0g;
        boolean zA0Q = C24750yX.A0Q(0, sticker, c5vy);
        C39196Iiu c39196Iiu = this.A01;
        if (c39196Iiu.A0I != null) {
            C41954JsP c41954JsP = (C41954JsP) C273418w.A0D(c39196Iiu.A09);
            ArrayList arrayListA0V = c39196Iiu.A0N.A0V();
            ThreadKey threadKey = c39196Iiu.A0F;
            long jA0w = threadKey != null ? threadKey.A0w() : 0L;
            String str3 = str;
            String str4 = c41954JsP.A00;
            if (str4 != null) {
                C40593JKj c40593JKj = (C40593JKj) C273418w.A0D(c41954JsP.A02);
                Integer num = C0RG.A01;
                if (str == null) {
                    str3 = "";
                }
                Integer numA01 = C41954JsP.A01(sticker);
                EnumC39761IuU enumC39761IuU = EnumC39761IuU.A02;
                String strA00 = sticker.A00();
                long jLongValue = (strA00 == null || (lA0g = AbstractC18180ln.A0g(strA00)) == null) ? 0L : lA0g.longValue();
                boolean zA02 = C41954JsP.A02(c41954JsP);
                int iA00 = C41954JsP.A00(arrayListA0V);
                C0M4 c0m4 = c41954JsP.A04.A00;
                c0m4.get();
                boolean zA01 = C174048Ar.A01(sticker);
                c0m4.get();
                boolean zA00 = C174048Ar.A00(sticker);
                Boolean boolValueOf = Boolean.valueOf(zA01);
                C18O.A1L(num, 0, numA01);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40593JKj.A00), C18M.A00(1005));
                C37673Hum c37673Hum = new C37673Hum();
                AbstractC42029Ju9.A07(c37673Hum, numA01, i, jLongValue);
                AbstractC42029Ju9.A04(c37673Hum, enumC39761IuU);
                c37673Hum.A07("sticker_usage_type", num.intValue() != zA0Q ? "story" : "message_thread");
                c37673Hum.A06("sticker_usage_id", Long.valueOf(jA0w));
                AbstractC36437HSs.A1M(c37673Hum, zA02);
                c37673Hum.A06("total_avatar_stickers", C18N.A0l(iA00));
                c37673Hum.A07("sticker_template_name", null);
                c37673Hum.A07("search_query", str3);
                c37673Hum.A07("sticker_usage_id_extra", null);
                c37673Hum.A03("is_social_sticker", boolValueOf);
                c37673Hum.A03("is_instant_avatar_sticker", Boolean.valueOf(zA00));
                if (AbstractC36436HSr.A1Y(c37673Hum, c62112rgA0A, "sticker_id", null)) {
                    AbstractC42029Ju9.A03(c37673Hum, c62112rgA0A, num, str4);
                    c62112rgA0A.Beo();
                }
            }
            InterfaceC44608KzS interfaceC44608KzS = c39196Iiu.A0I;
            if (interfaceC44608KzS != null) {
                interfaceC44608KzS.CWn(sticker, c5vy, bool, str, str2, i);
            }
        }
    }

    @Override // p000X.InterfaceC44608KzS
    public void Clr() {
    }

    @Override // p000X.InterfaceC44608KzS
    public void CmH(EditText editText, InterfaceC44271Kts interfaceC44271Kts) {
        C24750yX.A0G(editText, 0);
        InterfaceC44608KzS interfaceC44608KzS = this.A01.A0I;
        if (interfaceC44608KzS != null) {
            interfaceC44608KzS.CmH(editText, interfaceC44271Kts);
        }
    }

    @Override // p000X.InterfaceC44608KzS
    public void DJN(int i) {
        InterfaceC44608KzS interfaceC44608KzS = this.A01.A0I;
        if (interfaceC44608KzS != null) {
            interfaceC44608KzS.DJN(i);
        }
    }
}
