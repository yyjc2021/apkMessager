package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.montage.model.art.ArtPickerCategory;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.collect.ImmutableList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Qt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197209Qt extends AbstractC36548HYb implements CallerContextable {
    public static final String __redex_internal_original_name = "AvatarArtItemsLoader";
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Context A05;
    public final Context A06;

    /* JADX WARN: Illegal instructions before constructor call */
    public C197209Qt(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 2);
        ExecutorService executorService = (ExecutorService) C272118f.A01(16414);
        ExecutorService executorService2 = (ExecutorService) C272118f.A01(16421);
        C175508He c175508He = (C175508He) AbstractC272018e.A05(98478);
        AbstractC272018e.A05(83179);
        C125375vG c125375vG = (C125375vG) AbstractC272018e.A07(context, 98415);
        C272118f.A01(98435);
        super(context, C18N.A0D(), fbUserSession, (C175518Hf) C272118f.A01(98477), c175508He, c125375vG, executorService, executorService2);
        this.A00 = fbUserSession;
        this.A06 = context;
        this.A04 = C273518x.A00(98477);
        this.A03 = C273518x.A00(132317);
        this.A05 = C18N.A0D();
        this.A02 = C273318u.A00(69263);
        this.A01 = C273318u.A01(context, 69391);
    }

    @Override // p000X.AbstractC36548HYb
    public C84793wt A02(C201629hV c201629hV) {
        long jIntValue = c201629hV.A06 == null ? 0L : r0.intValue();
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C175518Hf c175518Hf = (C175518Hf) C273418w.A0D(this.A04);
        FbUserSession fbUserSession = this.A00;
        Map mapA00 = AbstractC175188Fq.A00(this.A05, (InterfaceC22254Aia) C273418w.A0D(c175518Hf.A02));
        C24750yX.A0C(mapA00);
        graphQlQueryParamSetA0U.A01(C92F.A00(mapA00), "device_capability");
        graphQlQueryParamSetA0U.A06("device_type", Build.MODEL);
        C273418w.A0G(((C123985sb) C273418w.A0D(this.A01)).A00);
        graphQlQueryParamSetA0U.A04("fetch_animated_thumbnail", Boolean.valueOf(C18N.A1V(C1DO.A0A, C1CO.A08(), !C8BV.A00(fbUserSession) ? 36313901247700922L : 36313901248094140L)));
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C194509Fq.class, null, "AvatarEffectQuery", null, "fbandroid", null, -1518649487, 0, 4029523714L, 4029523714L, false, true));
        c84793wtA0F.A0B(jIntValue);
        c84793wtA0F.A0C(jIntValue);
        return c84793wtA0F;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC36548HYb
    public /* bridge */ /* synthetic */ C21065A0w A03(Object obj, Map map) {
        C21065A0w c21065A0w;
        IllegalStateException illegalStateExceptionA0P;
        HT4 ht4A0F;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4;
        HT4 ht4A0J3;
        HT4 ht42;
        HT4 ht4A0J4;
        String strA0n;
        Uri uriA04;
        HT4 ht43 = (HT4) obj;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (ht43 == null || (ht4A0F = AbstractC165607oQ.A0F(ht43, C194499Fp.class, 251697273)) == null || (ht4A0J = C18N.A0J(ht4A0F, C194489Fo.class, 92645877, 2136597405)) == null || ht4A0J.A0N(C194479Fn.class, -232687074) == null) {
            c21065A0w = new C21065A0w(linkedHashMapA10);
            illegalStateExceptionA0P = AnonymousClass001.A0P("viewer, actor or inlineUser is null");
        } else {
            HT4 ht4A0F2 = AbstractC165607oQ.A0F(ht43, C194499Fp.class, 251697273);
            if (ht4A0F2 == null || (ht4A0J2 = C18N.A0J(ht4A0F2, C194489Fo.class, 92645877, 2136597405)) == null || (ht4 = (HT4) ht4A0J2.A0N(C194479Fn.class, -232687074)) == null || ht4.A0L(-664008627, C194469Fm.class, 1718032945) == null) {
                c21065A0w = new C21065A0w(linkedHashMapA10);
                C198619Zv c198619Zv = new C198619Zv();
                c198619Zv.errorCode = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                illegalStateExceptionA0P = c198619Zv;
            } else {
                HT4 ht4A0F3 = AbstractC165607oQ.A0F(ht43, C194499Fp.class, 251697273);
                if (ht4A0F3 == null || (ht4A0J3 = C18N.A0J(ht4A0F3, C194489Fo.class, 92645877, 2136597405)) == null || (ht42 = (HT4) ht4A0J3.A0N(C194479Fn.class, -232687074)) == null || (ht4A0J4 = C18N.A0J(ht42, C194469Fm.class, -664008627, 1718032945)) == null) {
                    return C21065A0w.A04;
                }
                ArtPickerCategory artPickerCategory = new ArtPickerCategory(C8I3.AVATAR_EFFECT, "DUMMY_SECTION_ID_AVATAR", "", "", "", false, false);
                HT4 ht44 = (HT4) AbstractC12100Xa.A0V(AbstractC165607oQ.A0x(ht4A0J4, C194459Fl.class, -1250841665, -1405531041));
                if (ht44 == null) {
                    c21065A0w = new C21065A0w(linkedHashMapA10);
                    C198619Zv c198619Zv2 = new C198619Zv();
                    c198619Zv2.errorCode = 100;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    illegalStateExceptionA0P = c198619Zv2;
                } else {
                    HT4 ht4A0J5 = C18N.A0J(ht4A0J4, C194409Fg.class, -1660450956, -1617612695);
                    if (ht4A0J5 == null || (strA0n = ht4A0J5.A0n()) == null) {
                        HT4 ht4A0J6 = C18N.A0J(ht44, C194449Fk.class, 1330532588, -1716408703);
                        strA0n = ht4A0J6 != null ? ht4A0J6.A0n() : null;
                    }
                    HT4 ht4A0J7 = C18N.A0J(ht4A0J4, C194399Ff.class, -2009842629, 1708195298);
                    String strA0n2 = ht4A0J7 != null ? ht4A0J7.A0n() : null;
                    C273418w.A0G(this.A01);
                    boolean zA00 = C123985sb.A00(this.A00);
                    QXL qxl = (QXL) C273418w.A0D(this.A03);
                    HT4 ht4A0J8 = C18N.A0J(ht44, C194429Fi.class, 297668752, -1811487574);
                    EffectItem effectItemA00 = null;
                    uriA04 = null;
                    Uri uriA042 = null;
                    effectItemA00 = null;
                    if (ht4A0J8 != null && AbstractC165647oU.A0K(ht4A0J8, C194569Fw.class, 2071492874, -287252873).A0L(2066854973, C194559Fv.class, 1869436202) != null) {
                        String strA0k = ht44.A0L(757376421, C194439Fj.class, 491537473) != null ? C18N.A0J(ht44, C194439Fj.class, 757376421, 491537473).A0k() : null;
                        String strA0m = ht44.A0L(1995313680, C194419Fh.class, -1120496267) == null ? null : C18N.A0J(ht44, C194419Fh.class, 1995313680, -1120496267).A0m();
                        if (strA0n == null) {
                            uriA04 = null;
                        } else {
                            uriA04 = null;
                            try {
                                uriA04 = C0C4.A04(strA0n);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                        }
                        if (strA0n2 != null) {
                            try {
                                uriA042 = C0C4.A04(strA0n2);
                            } catch (SecurityException | UnsupportedOperationException unused2) {
                            }
                        }
                        String strA0l = ht44.A0l() != null ? ht44.A0l() : "";
                        String strA0m2 = ht44.A0m();
                        ImmutableList immutableListA0e = ht44.A0e(PhE.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1585575718);
                        C24750yX.A0C(immutableListA0e);
                        effectItemA00 = N60.A00(null, uriA04, uriA04, uriA042, null, (C194569Fw) AbstractC165607oQ.A0H(ht4A0J8, C194569Fw.class, 2071492874, -287252873), artPickerCategory, qxl, immutableListA0e, strA0l, strA0k, strA0m2, null, null, null, null, strA0m, null, null, ht44.getDoubleValue(-77102307), ht44.getTimeValue(1932333101), false, false, ht44.getBooleanValue(1107783685), zA00);
                    }
                    String strValueOf = String.valueOf(ht44.A0L(297668752, C194429Fi.class, -1811487574));
                    if (effectItemA00 != null) {
                        linkedHashMapA10.put(artPickerCategory, ImmutableList.m411of((Object) effectItemA00));
                        return new C21065A0w(linkedHashMapA10);
                    }
                    c21065A0w = new C21065A0w(linkedHashMapA10);
                    illegalStateExceptionA0P = AnonymousClass001.A0P(AbstractC93764aE.A0b("Parsing effect failed: instance(", strValueOf));
                }
            }
        }
        c21065A0w.A02 = illegalStateExceptionA0P;
        return c21065A0w;
    }

    @Override // p000X.AbstractC36548HYb
    public /* bridge */ /* synthetic */ C156977Xi A04(Object obj) {
        return new C156977Xi(C18N.A0c());
    }

    @Override // p000X.AbstractC36548HYb
    public void A05() {
        AbstractC186918qp.A01(this.A02);
    }

    @Override // p000X.AbstractC36548HYb
    public void A06() {
        AbstractC186918qp.A00(this.A02).markerPoint(5505089, "SUCCESS_NETWORK");
    }

    @Override // p000X.AbstractC36548HYb
    public void A07() {
        AbstractC186918qp.A01(this.A02);
    }

    @Override // p000X.AbstractC36548HYb
    public void A08() {
        AbstractC186918qp.A00(this.A02).markerPoint(5505089, "SERVER_FETCH");
    }

    @Override // p000X.AbstractC36548HYb
    public void A0B(C201629hV c201629hV) {
        AbstractC186918qp.A01(this.A02);
    }

    @Override // p000X.AbstractC36548HYb
    public void A0C(C201629hV c201629hV) {
        AbstractC186918qp.A00(this.A02).markerEnd(5505089, (short) 2);
    }

    @Override // p000X.AbstractC36548HYb
    public void A0D(C201629hV c201629hV) {
        AbstractC186918qp.A02((AbstractC186918qp) C273418w.A0D(this.A02), 5505089);
    }
}
