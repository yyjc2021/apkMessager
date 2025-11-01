package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8qa */
/* loaded from: classes5.dex */
public final class C186768qa extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f460$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186768qa(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        super(0);
        this.f460$t = i;
        this.A01 = obj;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A00 = obj4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws Resources.NotFoundException {
        switch (this.f460$t) {
            case 0:
                ((C2JG) this.A00).A05(C21771Aa8.A00);
                C168827uu c168827uu = (C168827uu) this.A01;
                C1512972b c1512972b = (C1512972b) this.A03;
                long jA0w = c1512972b.A01.A0w();
                C72W c72w = c1512972b.A07;
                C168827uu.A00(c168827uu, c72w != null ? c72w.A06 : null, null, jA0w, 7L, 1L, false);
                Context contextA00 = AbstractC480329m.A00((C2H4) this.A02);
                Map mapA0z = AbstractC165637oT.A0z(AbstractC22351AkC.A00(758), null, C18N.A17(AbstractC22351AkC.A00(512), String.valueOf(jA0w)), C18N.A17("listing_id", c72w != null ? c72w.A06 : null));
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                if (AbstractC165637oT.A09(linkedHashMapA10, mapA0z) < 0) {
                    throw AbstractC165607oQ.A0z();
                }
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DHI.A00);
                }
                new C48944Ndo(true, "com.bloks.www.marketplace.messenger.smartreply.bottomsheet.sq", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 3600L, true).A02(new C44971LEw(new C44970LEv(null, null, true, false), false, null, null, null), AbstractC40364JBh.A00(contextA00, null, true), null, false);
                return C0Es.A00;
            case 1:
                C177668Wg c177668Wg = (C177668Wg) this.A03;
                if (c177668Wg.A00 != EnumC177648We.A02) {
                    ((Handler) this.A01).removeCallbacks((Runnable) this.A02);
                }
                ((C2JG) this.A00).A05(new C29963E3e(c177668Wg, 10));
                return null;
            case 2:
                ((C177668Wg) this.A03).A04.invoke(EnumC177648We.A02);
                ((C2JG) this.A00).A03(C1925195w.A03);
                return new C2JO(new C22408Al8(44, this.A01, this.A02));
            case 3:
                C146156s1 c146156s1 = (C146156s1) this.A03;
                InterfaceC89594Fw interfaceC89594Fw = C146156s1.A0m;
                ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) this.A02;
                HeterogeneousMap heterogeneousMap = c146156s1.A0H;
                C24750yX.A0G(heterogeneousMap, 5);
                ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(ThreadViewAiBotParamsMetadata.A10);
                int i = 0;
                if ((threadViewAiBotParamsMetadata == null || !threadViewAiBotParamsMetadata.A0Q) && threadThemeInfo != null) {
                    i = threadThemeInfo.A0O;
                }
                return Integer.valueOf(i);
            case 4:
                AnonymousClass857 anonymousClass857 = (AnonymousClass857) this.A03;
                C479229a c479229a = (C479229a) this.A02;
                CharSequence charSequence = (CharSequence) this.A01;
                EnumC130866Dq enumC130866Dq = anonymousClass857.A0A;
                int i2 = 0;
                C24750yX.A0G(enumC130866Dq, 0);
                int iOrdinal = enumC130866Dq.ordinal();
                if (iOrdinal == 2 || iOrdinal == 5) {
                    i2 = C01892.fb_ic_privacy_filled_16;
                } else if (iOrdinal == 16) {
                    i2 = C01892.fb_ic_automation_filled_12;
                }
                Integer numValueOf = Integer.valueOf(i2);
                if (i2 != 0 && numValueOf != null) {
                    C45801zo c45801zo = (C45801zo) C272118f.A01(67699);
                    Context context = c479229a.A06.A0C;
                    Resources resources = context.getResources();
                    C24750yX.A0C(resources);
                    boolean z = anonymousClass857.A0F;
                    Drawable drawableA01 = c45801zo.A01(i2, z ? anonymousClass857.A01 : anonymousClass857.A03);
                    if (drawableA01 != null) {
                        int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190038);
                        drawableA01.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                        C58572jt c58572jt = new C58572jt(drawableA01, 0, resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190008), 1);
                        Resources resources2 = context.getResources();
                        C24750yX.A0C(resources2);
                        C0DK c0dk = new C0DK(resources2);
                        if (z) {
                            c0dk.A05(new RelativeSizeSpan(1.6f), 17);
                        }
                        c0dk.A05(c58572jt, 17);
                        c0dk.A03("\u00a0");
                        c0dk.A01();
                        if (z) {
                            c0dk.A01();
                            c0dk.A05(new C42167Jym(1.3f), 17);
                        }
                        c0dk.A03("\u00a0");
                        String str = anonymousClass857.A0D;
                        if (str != null && str.length() != 0) {
                            AbstractC165617oR.A15(c0dk, str, new ForegroundColorSpan(anonymousClass857.A04), 17);
                            c0dk.A03("\n");
                        }
                        if (z) {
                            c0dk.A01();
                            c0dk.A05(new C42167Jym(1.1f), 17);
                        }
                        c0dk.A03(charSequence);
                        if (z) {
                            c0dk.A01();
                        }
                        return c0dk.A00();
                    }
                }
                return charSequence;
            default:
                C1730586e c1730586e = (C1730586e) this.A03;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                Photo photo = (Photo) this.A02;
                return photo == null ? C05A.A0E() : c1730586e.A00.AyZ(fbUserSession, (AbstractC187088rA) this.A01, photo);
        }
    }
}
