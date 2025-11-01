package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.compose.p002ui.platform.AndroidCompositionLocals_androidKt;
import com.facebook.orca.R;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.S5m, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56418S5m extends AbstractC58722TbZ implements UCX, UCW, InterfaceC60063U5x, UCP {
    public float A00;
    public float A01;
    public long A02;
    public C56376S3v A03;
    public InterfaceC60051U5l A04;
    public C56360S3e A05;
    public S3Z A06;
    public C57166ShY A07;
    public U7d A08;
    public Function0 A09;
    public boolean A0A;
    public boolean A0B;

    public static final void A00(UBp uBp, C56418S5m c56418S5m) {
        final S3Z s3z;
        float fCenterX;
        float fCenterY;
        Object obj;
        if (!(uBp instanceof TZ0)) {
            if (((uBp instanceof TZ2) || (uBp instanceof TZ1)) && (s3z = c56418S5m.A06) != null) {
                long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                Runnable runnable = s3z.A03;
                if (runnable != null) {
                    s3z.removeCallbacks(runnable);
                    runnable.run();
                }
                Long l = s3z.A02;
                if (jCurrentAnimationTimeMillis - (l != null ? l.longValue() : 0L) < 5) {
                    Runnable runnable2 = new Runnable() { // from class: X.Tsu
                        public static final String __redex_internal_original_name = "RippleHostView$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            S3Z s3z2 = s3z;
                            C56354S2j c56354S2j = s3z2.A00;
                            if (c56354S2j != null) {
                                c56354S2j.setState(S3Z.A06);
                            }
                            s3z2.A03 = null;
                        }
                    };
                    s3z.A03 = runnable2;
                    s3z.postDelayed(runnable2, 50L);
                } else {
                    int[] iArr = S3Z.A06;
                    C56354S2j c56354S2j = s3z.A00;
                    if (c56354S2j != null) {
                        c56354S2j.setState(iArr);
                    }
                }
                s3z.A02 = Long.valueOf(jCurrentAnimationTimeMillis);
                return;
            }
            return;
        }
        TZ0 tz0 = (TZ0) uBp;
        long j = c56418S5m.A02;
        float f = c56418S5m.A01;
        C56360S3e c56360S3e = c56418S5m.A05;
        if (c56360S3e == null) {
            Object parent = (View) AbstractC57405Smj.A00(AndroidCompositionLocals_androidKt.A02, c56418S5m);
            do {
                obj = parent;
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) obj;
                    int childCount = viewGroup.getChildCount();
                    int i = 0;
                    while (true) {
                        if (i >= childCount) {
                            Context context = viewGroup.getContext();
                            c56360S3e = new C56360S3e(context);
                            c56360S3e.A00 = 5;
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            c56360S3e.A03 = arrayListA0t;
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            c56360S3e.A04 = arrayListA0t2;
                            c56360S3e.A02 = new TBX();
                            c56360S3e.setClipChildren(false);
                            S3Z s3z2 = new S3Z(context);
                            c56360S3e.addView(s3z2);
                            arrayListA0t.add(s3z2);
                            arrayListA0t2.add(s3z2);
                            c56360S3e.A01 = 1;
                            c56360S3e.setTag(R.id._name_removed__res_0x7f0b09db, true);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            viewGroup.addView(c56360S3e);
                            break;
                        }
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt instanceof C56360S3e) {
                            c56360S3e = (C56360S3e) childAt;
                            break;
                        }
                        i++;
                    }
                    c56418S5m.A05 = c56360S3e;
                } else {
                    parent = ((View) parent).getParent();
                }
            } while (parent instanceof View);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Couldn't find a valid parent for ");
            sbA0k.append(obj);
            throw AnonymousClass001.A0M(". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?", sbA0k);
        }
        C24750yX.A0F(c56360S3e);
        TBX tbx = c56360S3e.A02;
        S3Z s3z3 = (S3Z) tbx.A01.get(c56418S5m);
        if (s3z3 == null) {
            List list = c56360S3e.A04;
            C24750yX.A0G(list, 0);
            s3z3 = (S3Z) (list.isEmpty() ? null : list.remove(0));
            if (s3z3 == null) {
                int i2 = c56360S3e.A01;
                List list2 = c56360S3e.A03;
                C24750yX.A0G(list2, 0);
                if (i2 > AnonymousClass001.A05(list2)) {
                    s3z3 = new S3Z(c56360S3e.getContext());
                    c56360S3e.addView(s3z3);
                    list2.add(s3z3);
                } else {
                    s3z3 = (S3Z) list2.get(c56360S3e.A01);
                    Map map = tbx.A00;
                    InterfaceC60063U5x interfaceC60063U5x = (InterfaceC60063U5x) map.get(s3z3);
                    if (interfaceC60063U5x != null) {
                        C56418S5m c56418S5m2 = (C56418S5m) interfaceC60063U5x;
                        c56418S5m2.A06 = null;
                        AbstractC57407Sml.A00(c56418S5m2);
                        Map map2 = tbx.A01;
                        Object obj2 = map2.get(interfaceC60063U5x);
                        if (obj2 != null) {
                            map.remove(obj2);
                        }
                        map2.remove(interfaceC60063U5x);
                        s3z3.A00();
                    }
                }
                int i3 = c56360S3e.A01;
                c56360S3e.A01 = i3 < c56360S3e.A00 + (-1) ? i3 + 1 : 0;
            }
            tbx.A01.put(c56418S5m, s3z3);
            tbx.A00.put(s3z3, c56418S5m);
        }
        boolean z = c56418S5m.A0A;
        int iA01 = C09670Ly.A01(f);
        long jBUp = c56418S5m.A08.BUp();
        float f2 = ((C57315SlE) c56418S5m.A09.invoke()).A03;
        C59819TyB c59819TyBA00 = C59819TyB.A00(c56418S5m, 27);
        if (s3z3.A00 == null || !C24750yX.areEqual(Boolean.valueOf(z), s3z3.A01)) {
            C56354S2j c56354S2j2 = new C56354S2j(ColorStateList.valueOf(-16777216), null, z ? new ColorDrawable(-1) : null);
            c56354S2j2.A02 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            s3z3.setBackground(c56354S2j2);
            s3z3.A00 = c56354S2j2;
            s3z3.A01 = Boolean.valueOf(z);
        }
        C56354S2j c56354S2j3 = s3z3.A00;
        C24750yX.A0F(c56354S2j3);
        s3z3.A04 = c59819TyBA00;
        s3z3.A01(f2, iA01, j, jBUp);
        if (z) {
            long j2 = tz0.A00;
            fCenterX = AbstractC36440HSv.A00(j2);
            fCenterY = AbstractC56224RyX.A03(j2);
        } else {
            fCenterX = c56354S2j3.getBounds().centerX();
            fCenterY = c56354S2j3.getBounds().centerY();
        }
        c56354S2j3.setHotspot(fCenterX, fCenterY);
        long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable3 = s3z3.A03;
        if (runnable3 != null) {
            s3z3.removeCallbacks(runnable3);
            runnable3.run();
        }
        int[] iArr2 = S3Z.A05;
        C56354S2j c56354S2j4 = s3z3.A00;
        if (c56354S2j4 != null) {
            c56354S2j4.setState(iArr2);
        }
        s3z3.A02 = Long.valueOf(jCurrentAnimationTimeMillis2);
        c56418S5m.A06 = s3z3;
        AbstractC57407Sml.A00(c56418S5m);
    }

    @Override // p000X.UCW
    public void APU(UCD ucd) {
        ucd.APe();
        C57166ShY c57166ShY = this.A07;
        if (c57166ShY != null) {
            float f = this.A01;
            long jBUp = this.A08.BUp();
            float fA00 = C58620TZt.A00(c57166ShY.A00.A02);
            if (fA00 > 0.0f) {
                long jA02 = TSS.A02(fA00, jBUp);
                if (c57166ShY.A04) {
                    long jBEG = ucd.BEG();
                    float fA002 = AbstractC36440HSv.A00(jBEG);
                    float fA03 = AbstractC56224RyX.A03(jBEG);
                    C58666Tad c58666Tad = (C58666Tad) ucd.AkY();
                    C58667Tae c58667Tae = c58666Tad.A02;
                    C58450TGl c58450TGl = c58667Tae.A02;
                    long j = c58450TGl.A00;
                    c58450TGl.A01.CtZ();
                    try {
                        ((C58666Tad) ((C58669Tag) c58666Tad.A01).A00).A02.A02.A01.AGA(0.0f, 0.0f, fA002, fA03);
                        ucd.APd(C56430S6d.A00, f, 3, jA02, ucd.AeI());
                    } finally {
                        c58667Tae.A02.A01.CsS();
                        c58667Tae.A02.A00 = j;
                    }
                } else {
                    ucd.APd(C56430S6d.A00, f, 3, jA02, ucd.AeI());
                }
            }
        }
        UB7 ub7A00 = C58450TGl.A00(ucd);
        S3Z s3z = this.A06;
        if (s3z != null) {
            long j2 = this.A02;
            s3z.A01(((C57315SlE) this.A09.invoke()).A03, C09670Ly.A01(this.A01), j2, this.A08.BUp());
            s3z.draw(AbstractC58481TIl.A00(ub7A00));
        }
    }

    @Override // p000X.UCW
    public /* synthetic */ void CDs() {
    }

    @Override // p000X.UCX
    public /* synthetic */ void CKD(InterfaceC60153UAx interfaceC60153UAx) {
    }

    @Override // p000X.UCX
    public void COx(long j) {
        float fDFA;
        this.A0B = true;
        InterfaceC60178UCi interfaceC60178UCi = TVU.A02(this).A0H;
        long jA00 = AbstractC57430Sn9.A00(j);
        this.A02 = jA00;
        float f = this.A00;
        if (Float.isNaN(f)) {
            boolean z = this.A0A;
            long jA0T = AbstractC56226RyZ.A0T(AbstractC36439HSu.A01(jA00), AbstractC56224RyX.A04(jA00, KeyPairVersion.UINT32MAX));
            fDFA = ((float) AbstractC56224RyX.A00(AbstractC36440HSv.A00(jA0T), AbstractC56224RyX.A03(jA0T))) / 2.0f;
            if (z) {
                fDFA += interfaceC60178UCi.DFA(10.0f);
            }
        } else {
            fDFA = interfaceC60178UCi.DFA(f);
        }
        this.A01 = fDFA;
        C56376S3v c56376S3v = this.A03;
        Object[] objArr = c56376S3v.A01;
        int i = c56376S3v.A00;
        for (int i2 = 0; i2 < i; i2++) {
            A00((UBp) objArr[i2], this);
        }
        c56376S3v.A04();
    }
}
