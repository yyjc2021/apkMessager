package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.privacy.zone.policy.ZonePolicy;
import java.util.HashMap;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* renamed from: X.NgM, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49090NgM implements InterfaceC44638Kzx {
    public Bundle A00;
    public NOT A01;
    public OZQ A02;
    public OY0 A03;
    public Integer A04;
    public String A05;
    public HashMap A06;
    public Callable A07;
    public boolean A08;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dd  */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r3v7, types: [X.HiN, android.graphics.drawable.Drawable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9, types: [android.graphics.drawable.Drawable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Drawable A00(Context context, Integer num) throws Resources.NotFoundException {
        boolean z;
        C37074Hi7 c37074Hi7A00;
        boolean z2;
        OY0 oy0 = this.A03;
        AbstractC48721NNh.A00(oy0, "IABTabs.tabsIcon.shown_start");
        int iA01 = AnonymousClass001.A01(this.A07.call());
        if (C18N.A1X(AbstractC93744aC.A0L(AbstractC47559MkP.A01), 36320962171126801L)) {
            HashMap map = this.A06;
            Integer numValueOf = Integer.valueOf(iA01);
            ?? r3 = (Drawable) map.get(numValueOf);
            C37074Hi7 c37074Hi7A002 = r3;
            if (r3 == 0) {
                if (num == C0RG.A01) {
                    c37074Hi7A002 = AbstractC47016Maj.A00(context, C01892.fb_ic_tabs_icon_stacked_outline_24);
                } else if (A01(this) || A02(this)) {
                    z2 = true;
                    ?? c37090HiN = new C37090HiN();
                    c37090HiN.A01 = context;
                    c37090HiN.A00 = iA01;
                    c37090HiN.A05 = z2;
                    Integer num2 = C0RG.A0C;
                    c37090HiN.A02 = AnonymousClass016.A00(num2, C50367OOd.A01(c37090HiN, 47));
                    c37090HiN.A04 = AnonymousClass016.A00(num2, C50367OOd.A01(c37090HiN, 49));
                    c37090HiN.A03 = AnonymousClass016.A00(num2, C50367OOd.A01(c37090HiN, 48));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c37074Hi7A002 = c37090HiN;
                } else {
                    z2 = false;
                    if (A03(this)) {
                    }
                    ?? c37090HiN2 = new C37090HiN();
                    c37090HiN2.A01 = context;
                    c37090HiN2.A00 = iA01;
                    c37090HiN2.A05 = z2;
                    Integer num22 = C0RG.A0C;
                    c37090HiN2.A02 = AnonymousClass016.A00(num22, C50367OOd.A01(c37090HiN2, 47));
                    c37090HiN2.A04 = AnonymousClass016.A00(num22, C50367OOd.A01(c37090HiN2, 49));
                    c37090HiN2.A03 = AnonymousClass016.A00(num22, C50367OOd.A01(c37090HiN2, 48));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c37074Hi7A002 = c37090HiN2;
                }
            }
            if (A03(this) || A01(this) || A02(this)) {
                this.A01.A06(C18N.A0G(), ZonePolicy.A03, "CALL_EXTENSION_TABS_ICON_DOT_BADGE_SHOWN", AbstractC93754aD.A0y("iaw_session_id", this.A05, C18N.A17("action", "ACTION_TABS_ICON_DOT_BADGE_SHOWN")));
                c37074Hi7A00 = c37074Hi7A002;
            } else {
                map.put(numValueOf, c37074Hi7A002);
                c37074Hi7A00 = c37074Hi7A002;
            }
        } else if (num == C0RG.A01) {
            c37074Hi7A00 = AbstractC47016Maj.A00(context, C01892.fb_ic_tabs_icon_stacked_outline_24);
        } else if (A01(this) || A02(this)) {
            z = true;
            C37074Hi7 c37074Hi7 = new C37074Hi7();
            c37074Hi7.A01 = context;
            c37074Hi7.A00 = iA01;
            c37074Hi7.A03 = z;
            Paint paint = new Paint();
            paint.setColor(AbstractC22353AkE.A03(context, EnumC41571rt.A1U));
            paint.setTextSize(32.0f);
            paint.setStrokeWidth(4.0f);
            paint.setStyle(Paint.Style.STROKE);
            c37074Hi7.A02 = paint;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c37074Hi7A00 = c37074Hi7;
        } else {
            z = false;
            if (A03(this)) {
            }
            C37074Hi7 c37074Hi72 = new C37074Hi7();
            c37074Hi72.A01 = context;
            c37074Hi72.A00 = iA01;
            c37074Hi72.A03 = z;
            Paint paint2 = new Paint();
            paint2.setColor(AbstractC22353AkE.A03(context, EnumC41571rt.A1U));
            paint2.setTextSize(32.0f);
            paint2.setStrokeWidth(4.0f);
            paint2.setStyle(Paint.Style.STROKE);
            c37074Hi72.A02 = paint2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c37074Hi7A00 = c37074Hi72;
        }
        AbstractC48721NNh.A00(oy0, "IABTabs.tabsIcon.shown_end");
        return c37074Hi7A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(C49090NgM c49090NgM) {
        boolean z;
        NCo nCo;
        if (!AbstractC47559MkP.A00.A01() || !C18N.A1X(AbstractC93744aC.A0L(AbstractC47559MkP.A01), 36320962172830750L)) {
            return false;
        }
        Integer numBDN = AbstractC47072Mbq.A00().BDN();
        boolean z2 = c49090NgM.A08;
        if (numBDN != C0RG.A0C) {
            z = numBDN == C0RG.A0N;
        }
        if (z2 && !z) {
            return false;
        }
        synchronized (NBX.A01) {
            nCo = NBX.A00;
            if (nCo == null) {
                nCo = new NCo();
                NBX.A00 = nCo;
            }
        }
        return C18N.A05(C273418w.A0B(nCo.A00), NCo.A00(nCo, "tabs_num_new_oc_oe_ads_after_badge")) > 0;
    }

    public static final boolean A02(C49090NgM c49090NgM) {
        Integer num;
        C273418w c273418w = AbstractC47559MkP.A01;
        if (!C18N.A1X(AbstractC93744aC.A0L(c273418w), 36320962171061264L)) {
            return false;
        }
        int iA01 = AnonymousClass001.A01(c49090NgM.A07.call());
        boolean z = c49090NgM.A08;
        boolean zAr8 = AbstractC47072Mbq.A00().Ar8();
        if (z) {
            String strA0k = C18O.A0k(AbstractC93744aC.A0L(c273418w), 36883912123483625L);
            Integer[] numArrA00 = C0RG.A00(2);
            int length = numArrA00.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    num = C0RG.A00;
                    break;
                }
                num = numArrA00[i];
                if ((1 - num.intValue() != 0 ? "DEFAULT" : "ORGANIC_ONLY").equals(strA0k)) {
                    break;
                }
                i++;
            }
            if (num == C0RG.A01) {
                return false;
            }
        }
        long j = iA01;
        long jA0B = C18N.A0B(AbstractC93744aC.A0L(c273418w), 36602437146908910L);
        if (jA0B <= 0) {
            jA0B = 2;
        }
        return j >= jA0B && !zAr8;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A03(C49090NgM c49090NgM) {
        boolean z;
        NCo nCo;
        NEG neg = AbstractC47559MkP.A00;
        C273418w c273418w = AbstractC47559MkP.A01;
        boolean zA1X = C18N.A1X(AbstractC93744aC.A0L(c273418w), 36320962171257875L);
        AbstractC44810L6p.A1K(AbstractC93744aC.A0L(c273418w), 36320962173027361L);
        if (!zA1X) {
            return false;
        }
        boolean z2 = c49090NgM.A08;
        if (!neg.A01()) {
            return false;
        }
        boolean zA1X2 = C18N.A1X(AbstractC93744aC.A0L(c273418w), 36320962172830750L);
        Integer numBDN = AbstractC47072Mbq.A00().BDN();
        if (numBDN != C0RG.A0C) {
            z = numBDN == C0RG.A0N;
        }
        if (!((C18N.A1X(AbstractC93744aC.A0L(c273418w), 36320962173027361L) && z) || z2) || zA1X2) {
            return false;
        }
        synchronized (NBX.A01) {
            nCo = NBX.A00;
            if (nCo == null) {
                nCo = new NCo();
                NBX.A00 = nCo;
            }
        }
        return C18N.A05(C273418w.A0B(nCo.A00), NCo.A00(nCo, "tabs_num_new_oc_oe_ads_after_badge")) > 0;
    }

    @Override // p000X.InterfaceC44638Kzx
    public String AkF(Context context) {
        C24750yX.A0G(context, 0);
        return C18N.A0t(context, R.string._name_removed__res_0x7f140037);
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable As5(Context context) {
        C24750yX.A0G(context, 0);
        AbstractC93754aD.A13(context);
        return A00(context, this.A04);
    }

    @Override // p000X.InterfaceC44638Kzx
    public View.OnClickListener B3D() {
        return ViewOnClickListenerC48818NbV.A00(this, 20);
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable B3t(Context context) {
        C24750yX.A0G(context, 0);
        AbstractC93754aD.A13(context);
        return A00(context, this.A04);
    }

    @Override // p000X.InterfaceC44638Kzx
    public void CI7(String str) {
    }

    @Override // p000X.InterfaceC44638Kzx
    public boolean isEnabled() {
        return true;
    }
}
