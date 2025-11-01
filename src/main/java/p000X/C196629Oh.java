package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectAttribution;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Oh */
/* loaded from: classes5.dex */
public final class C196629Oh extends LithoView implements InterfaceC21975AdY {
    public C26732Cif A00;
    public C9RZ A01;
    public C8BV A02;
    public MigColorScheme A03;
    public MigColorScheme A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    /* JADX WARN: Removed duplicated region for block: B:54:0x001f A[PHI: r11
      0x001f: PHI (r11v1 com.facebook.mig.scheme.interfaces.MigColorScheme) = (r11v0 com.facebook.mig.scheme.interfaces.MigColorScheme), (r11v2 com.facebook.mig.scheme.interfaces.MigColorScheme) binds: [B:52:0x001a, B:47:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        MigColorScheme migColorScheme;
        String str;
        C26732Cif c26732Cif;
        C26733Cig c26733Cig;
        ADT adt = (ADT) interfaceC21880Abz;
        C24750yX.A0G(adt, 0);
        if (this.A05) {
            migColorScheme = this.A04;
            if (migColorScheme == null) {
                str = "userSelectedColorScheme";
            } else {
                Context context = getContext();
                FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
                EffectItem effectItem = adt.A01;
                C24750yX.A0C(effectItem);
                EffectAttribution effectAttribution = adt.A00;
                boolean z = adt.A02;
                boolean z2 = this.A05;
                boolean z3 = this.A06;
                boolean z4 = this.A07;
                C26732Cif c26732Cif2 = this.A00;
                C24750yX.A0G(fbUserSessionA0G, 1);
                C25095BqO c25095BqO = new C25095BqO();
                c25095BqO.A00 = fbUserSessionA0G;
                c25095BqO.A05 = migColorScheme;
                c25095BqO.A04 = effectItem;
                c25095BqO.A09 = z;
                c25095BqO.A06 = z2;
                c25095BqO.A07 = z3;
                c25095BqO.A08 = z4;
                c25095BqO.A01 = effectAttribution;
                c25095BqO.A03 = c26732Cif2;
                c25095BqO.A02 = CallerContext.A0B("EffectProfileCardComponentSpec");
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A10(c25095BqO);
                if (!this.A06) {
                    return;
                }
                if (this.A02 != null) {
                    ImmutableList immutableListA02 = effectItem.A02(C8BV.A00(AbstractC175878It.A01(this, "EffectProfileCardView")));
                    boolean z5 = effectItem.A0n;
                    if (z5 || !(immutableListA02 == null || immutableListA02.isEmpty())) {
                        C52788PtO c52788PtO = effectItem.A0D;
                        if (c52788PtO == null) {
                            if (immutableListA02 != null) {
                                C40290J8l c40290J8l = (C40290J8l) AbstractC272018e.A07(context, 114902);
                                AbstractC272018e.A07(context, 66397);
                                c40290J8l.A00(null, new NiO(this, 3), immutableListA02, AbstractC10760Rg.A0Z("messenger_rtc", "_debug_info_panel"), z5);
                                return;
                            }
                            return;
                        }
                        C48303Myv c48303Myv = c52788PtO.A00;
                        if (c48303Myv == null || (c26732Cif = this.A00) == null || (c26733Cig = c26732Cif.A00) == null) {
                            return;
                        }
                        c26733Cig.A00.A03(c48303Myv);
                        return;
                    }
                    return;
                }
                str = "featureEnabledChecker";
            }
        } else {
            migColorScheme = this.A03;
            if (migColorScheme == null) {
                str = "darkColorScheme";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(607109800);
        super.onAttachedToWindow();
        C9RZ c9rz = this.A01;
        if (c9rz == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c9rz.A0Z(this);
        C0DX.A0C(32132931, iA06);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(156513493);
        C9RZ c9rz = this.A01;
        if (c9rz == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c9rz.A0X();
        super.onDetachedFromWindow();
        C0DX.A0C(-1688928152, iA06);
    }
}
