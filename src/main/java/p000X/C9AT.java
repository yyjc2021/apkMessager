package p000X;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.widget.FacebookProgressCircleView;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.9AT, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9AT extends C44C implements View.OnClickListener, View.OnLongClickListener, CallerContextable {
    public static final String __redex_internal_original_name = "RtcCircularEffectViewHolder";
    public Context A00;
    public View A01;
    public View A02;
    public View A03;
    public View A04;
    public ImageView A05;
    public ImageView A06;
    public ImageView A07;
    public ProgressBar A08;
    public FbUserSession A09;
    public CallerContext A0A;
    public C92Q A0B;
    public C53F A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public C273418w A0J;
    public C273418w A0K;
    public C9AM A0L;
    public FacebookProgressCircleView A0M;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0A(EnumC39817IvO enumC39817IvO, double d) {
        boolean z;
        boolean z2;
        ProgressBar progressBar = this.A08;
        if (progressBar.getVisibility() != 0) {
            z = this.A0M.getVisibility() == 0;
        }
        int iOrdinal = enumC39817IvO.ordinal();
        if (iOrdinal != 0 && iOrdinal != 3) {
            if (iOrdinal == 1 || iOrdinal == 2) {
                if (enumC39817IvO == EnumC39817IvO.A05 || d == 0.0d) {
                    progressBar.setVisibility(0);
                } else {
                    FacebookProgressCircleView facebookProgressCircleView = this.A0M;
                    facebookProgressCircleView.setProgress(d);
                    facebookProgressCircleView.setVisibility(0);
                    progressBar.setVisibility(8);
                }
            } else if (iOrdinal != 4) {
                throw C18N.A16();
            }
            if (progressBar.getVisibility() == 0) {
                z2 = this.A0M.getVisibility() == 0;
            }
            return z == z2;
        }
        progressBar.setVisibility(8);
        this.A0M.setVisibility(8);
        if (progressBar.getVisibility() == 0) {
        }
        if (z == z2) {
        }
    }

    public boolean A0B(boolean z) {
        View view = this.A03;
        boolean zA1O = AnonymousClass001.A1O(view.getVisibility());
        view.setVisibility(AbstractC165627oS.A01(z ? 1 : 0));
        if (z) {
            this.A02.setVisibility(8);
            if (!C18N.A1X(AbstractC93744aC.A0L(((C205369ok) C273418w.A0D(this.A0F)).A00), 36319050908842898L)) {
                this.A08.setVisibility(8);
            }
        }
        return zA1O != z;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0256  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        C1918191y c1918191y;
        long jA01;
        boolean zA1P;
        EffectItem effectItem;
        String str;
        C191188zH c191188zH;
        int iHashCode;
        int i;
        int iA05 = C0DX.A05(1355517463);
        if (C18N.A1X(C1CO.A0B(view, 0), 2342155299845837523L)) {
            AbstractC41812Jo5.A01(view, 3);
        }
        C92Q c92q = this.A0B;
        if (c92q != null) {
            C9AM c9am = this.A0L;
            int iA03 = A03();
            EffectItem effectItemA01 = c92q.A01();
            if (effectItemA01 != null) {
                ((MobileConfigUnsafeContext) C1CO.A08()).Bfl(36320635751842420L);
            }
            int i2 = c92q.A00;
            if (i2 == 4) {
                C8I7 c8i7 = (C8I7) AbstractC165617oR.A0n(c9am, 66475);
                Integer numA00 = C8I7.A00(c8i7);
                c8i7.A04 = numA00;
                int iIntValue = numA00.intValue();
                if (iIntValue != 0) {
                    i = iIntValue == 1 ? 0 : -1;
                }
                C198619Zv c198619Zv = new C198619Zv();
                c198619Zv.errorCode = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C8I7.A04(c8i7, c198619Zv);
            } else {
                FbUserSession fbUserSession = c9am.A03;
                Integer numA002 = C9AM.A00(c9am);
                if (numA002 != null) {
                    c9am.A0C(numA002.intValue(), C9YI.A03);
                }
                if (effectItemA01 != null) {
                    boolean zA05 = C9AM.A05(c92q, c9am);
                    Context context = c9am.A01;
                    EffectItem effectItemA0C = ((C8JB) AbstractC29061Hl.A04(context, fbUserSession, 66075)).A0C();
                    if (effectItemA0C != null) {
                        C1918191y c1918191y2 = (C1918191y) C273418w.A0D(c9am.A0B);
                        long jA012 = effectItemA0C.A01();
                        C24750yX.A0G(fbUserSession, 0);
                        if (!AbstractC165637oT.A1a(fbUserSession)) {
                            C1918191y.A01(c1918191y2, jA012, (short) 4);
                            Number number = (Number) c1918191y2.A00.get(jA012);
                            if (number != null) {
                                C273418w.A0C(c1918191y2.A01).markerEnd(51970053, number.intValue(), (short) 4);
                            }
                        }
                    }
                    EffectItem effectItem2 = ((C8HU) AbstractC29061Hl.A04(context, fbUserSession, 66018)).A04;
                    long jA013 = effectItemA01.A01();
                    if (zA05) {
                        if (jA013 != -1) {
                            c1918191y = (C1918191y) C273418w.A0D(c9am.A0B);
                            jA01 = effectItemA01.A01();
                            if (effectItem2 == null || effectItem2.A01() != effectItemA01.A01()) {
                                z = false;
                            }
                            C24750yX.A0G(fbUserSession, 0);
                            if (!AbstractC165637oT.A1a(fbUserSession)) {
                                LongSparseArray longSparseArray = c1918191y.A00;
                                Number number2 = (Number) longSparseArray.get(jA01);
                                if (number2 != null) {
                                    iHashCode = number2.intValue();
                                } else {
                                    iHashCode = Long.valueOf(jA01).hashCode();
                                    longSparseArray.put(jA01, Integer.valueOf(iHashCode));
                                }
                                C1918191y.A00(c1918191y, 51970052, iHashCode, jA01);
                                if (z) {
                                    C1918191y.A00(c1918191y, 51970053, iHashCode, jA01);
                                }
                            }
                        }
                        FbUserSession fbUserSession2 = c9am.A03;
                        ((InterfaceC22197AhV) C273418w.A0D(((C8JB) AbstractC29061Hl.A04(c9am.A01, fbUserSession2, 66075)).A0R)).C2T(effectItemA01);
                        C209659yG c209659yG = (C209659yG) C273418w.A0D(c9am.A0E);
                        InterfaceC22288Aj8 interfaceC22288Aj8 = (InterfaceC22288Aj8) C1C7.A03(c209659yG.A03, fbUserSession2, 65971);
                        zA1P = AnonymousClass001.A1P(i2, 3);
                        effectItem = null;
                        String str2 = null;
                        if (zA1P) {
                            str = null;
                        } else {
                            if (!c209659yG.A07(effectItemA01)) {
                                if (!c209659yG.A08(effectItemA01)) {
                                    str2 = effectItemA01.A0X;
                                    effectItemA01.A01();
                                }
                                str = str2;
                                effectItem = effectItemA01;
                            }
                            Context context2 = c9am.A01;
                            C8HU c8hu = (C8HU) AbstractC29061Hl.A04(context2, fbUserSession, 66018);
                            Integer num = C0RG.A0u;
                            Integer num2 = C0RG.A00;
                            String strA0c = !AbstractC202069iL.A00(effectItemA01) ? AnonymousClass001.A0c(AbstractC165617oR.A0k(effectItemA01), c8hu.A0R) : null;
                            C2N6.A07(num, "effectTrigger");
                            A26 a26 = new A26(effectItemA01, num, num2, strA0c, null);
                            C8HY c8hy = (C8HY) AbstractC29061Hl.A04(context2, fbUserSession, 67687);
                            if ((effectItemA01.A06() || (!c8hy.A04(a26) && !c8hy.A05(new C22500Ame(iA03, 13, c92q, c9am)))) && !C8HY.A00(context2, a26, new C22500Ame(iA03, 14, c92q, c9am), new C191228zL(c9am, 43))) {
                                C9AM.A02(c92q, c9am, iA03);
                            }
                        }
                        if (effectItem == null) {
                            str = StrictModeDI.empty;
                        }
                        interfaceC22288Aj8.BfQ("EXPRESSION_EFFECT", AbstractC185028n2.A00("name", str, "idx", String.valueOf(iA03)));
                        String strA03 = (effectItem != null ? C8I3.NONE : ((BaseItem) effectItem).A04).A03();
                        c191188zH = (C191188zH) interfaceC22288Aj8;
                        C24750yX.A0G(strA03, 0);
                        if (!C191188zH.A04(c191188zH)) {
                            AbstractC165637oT.A0n().A04(c191188zH.A01, "effects_selected", strA03);
                        }
                        Context context22 = c9am.A01;
                        C8HU c8hu2 = (C8HU) AbstractC29061Hl.A04(context22, fbUserSession, 66018);
                        Integer num3 = C0RG.A0u;
                        Integer num22 = C0RG.A00;
                        if (!AbstractC202069iL.A00(effectItemA01)) {
                        }
                        C2N6.A07(num3, "effectTrigger");
                        A26 a262 = new A26(effectItemA01, num3, num22, strA0c, null);
                        C8HY c8hy2 = (C8HY) AbstractC29061Hl.A04(context22, fbUserSession, 67687);
                        if (effectItemA01.A06()) {
                            C9AM.A02(c92q, c9am, iA03);
                        } else {
                            C9AM.A02(c92q, c9am, iA03);
                        }
                    } else {
                        if (jA013 != -1) {
                            ((C4C8) C273418w.A0D(c9am.A08)).Chn(new AUG(fbUserSession, effectItemA01, c9am));
                        } else if (effectItemA0C != null) {
                            z = effectItem2 != null && effectItem2.A01() == effectItemA0C.A01();
                            c1918191y = (C1918191y) C273418w.A0D(c9am.A0B);
                            jA01 = effectItemA0C.A01();
                            C24750yX.A0G(fbUserSession, 0);
                            if (!AbstractC165637oT.A1a(fbUserSession)) {
                            }
                        }
                        FbUserSession fbUserSession22 = c9am.A03;
                        ((InterfaceC22197AhV) C273418w.A0D(((C8JB) AbstractC29061Hl.A04(c9am.A01, fbUserSession22, 66075)).A0R)).C2T(effectItemA01);
                        C209659yG c209659yG2 = (C209659yG) C273418w.A0D(c9am.A0E);
                        InterfaceC22288Aj8 interfaceC22288Aj82 = (InterfaceC22288Aj8) C1C7.A03(c209659yG2.A03, fbUserSession22, 65971);
                        zA1P = AnonymousClass001.A1P(i2, 3);
                        effectItem = null;
                        String str22 = null;
                        if (zA1P) {
                        }
                        if (effectItem == null) {
                        }
                        interfaceC22288Aj82.BfQ("EXPRESSION_EFFECT", AbstractC185028n2.A00("name", str, "idx", String.valueOf(iA03)));
                        String strA032 = (effectItem != null ? C8I3.NONE : ((BaseItem) effectItem).A04).A03();
                        c191188zH = (C191188zH) interfaceC22288Aj82;
                        C24750yX.A0G(strA032, 0);
                        if (!C191188zH.A04(c191188zH)) {
                        }
                        Context context222 = c9am.A01;
                        C8HU c8hu22 = (C8HU) AbstractC29061Hl.A04(context222, fbUserSession, 66018);
                        Integer num32 = C0RG.A0u;
                        Integer num222 = C0RG.A00;
                        if (!AbstractC202069iL.A00(effectItemA01)) {
                        }
                        C2N6.A07(num32, "effectTrigger");
                        A26 a2622 = new A26(effectItemA01, num32, num222, strA0c, null);
                        C8HY c8hy22 = (C8HY) AbstractC29061Hl.A04(context222, fbUserSession, 67687);
                        if (effectItemA01.A06()) {
                        }
                    }
                }
            }
        }
        C0DX.A0B(1878050739, iA05);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        EffectItem effectItemA01;
        C92Q c92q = this.A0B;
        if (c92q != null && c92q.A00 != 1 && (effectItemA01 = c92q.A01()) != null) {
            C91K c91k = (C91K) AbstractC29061Hl.A04(this.A00, this.A09, 66492);
            Integer num = C0RG.A01;
            C24750yX.A0G(num, 1);
            Iterator it = c91k.A04.iterator();
            while (it.hasNext()) {
                ((InterfaceC22165Agt) it.next()).CMk(effectItemA01, num);
            }
        }
        return true;
    }
}
