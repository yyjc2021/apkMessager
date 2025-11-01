package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.EnumMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A5W {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;

    private final void A00(InterfaceC21939Acy interfaceC21939Acy) throws Resources.NotFoundException {
        C8HU.A00(AbstractC165627oS.A0O(this.A05)).A00 = new C21149AAf(interfaceC21939Acy, this);
        C175488Hc c175488Hc = (C175488Hc) C273418w.A0D(this.A08);
        C9Y2 c9y2 = C9Y2.A03;
        C8I5 c8i5 = C8I5.A03;
        EnumMap enumMap = new EnumMap(C8I3.class);
        C209279xH c209279xH = new C209279xH(C8I3.AVATAR_SDK_PRESETS, 0);
        enumMap.put((EnumMap) c209279xH.A01, (C8I3) c209279xH);
        c175488Hc.A06(new C209399xV(c8i5, c9y2, AbstractC165607oQ.A0y(enumMap), null, null));
    }

    public static final void A01(C207029ru c207029ru, A5W a5w, Boolean bool, boolean z, boolean z2, boolean z3) throws Resources.NotFoundException {
        AbstractC165627oS.A0f(a5w.A04).A08();
        C8I7 c8i7A0f = AbstractC165627oS.A0f(a5w.A04);
        Integer numA00 = C8I7.A00(c8i7A0f);
        c8i7A0f.A04 = numA00;
        if (numA00 == C0RG.A0N && z2) {
            A02(c207029ru, a5w, bool, z, true, z3);
            a5w.A00(C21151AAh.A00);
            return;
        }
        C8I7 c8i7A0f2 = AbstractC165627oS.A0f(a5w.A04);
        Integer numA002 = C8I7.A00(c8i7A0f2);
        c8i7A0f2.A04 = numA002;
        if (numA002 != C0RG.A00) {
            A03(c207029ru, a5w, bool, z, z2, z3);
            return;
        }
        AbstractC165627oS.A0f(a5w.A04).A0B(new C9RH(c207029ru, a5w, bool, z, z2, z3));
        AbstractC165627oS.A0f(a5w.A04).A0E(false);
    }

    public static final void A02(C207029ru c207029ru, A5W a5w, Boolean bool, boolean z, boolean z2, boolean z3) {
        if (AbstractC165627oS.A0f(a5w.A04).A03 == C8I9.A02) {
            C8I7 c8i7A0f = AbstractC165627oS.A0f(a5w.A04);
            Integer numA00 = C8I7.A00(c8i7A0f);
            c8i7A0f.A04 = numA00;
            if (numA00 == C0RG.A0N && z2) {
                AbstractC165627oS.A0f(a5w.A04).A0A(c207029ru, bool, z3);
            } else {
                EffectItem effectItem = (EffectItem) AbstractC12100Xa.A0V(AbstractC165627oS.A0O(a5w.A05).A07(C8I3.AVATAR_SDK_PRESETS));
                if (effectItem == null) {
                    C8I7 c8i7A0f2 = AbstractC165627oS.A0f(a5w.A04);
                    C198619Zv c198619Zv = new C198619Zv();
                    c198619Zv.errorCode = 0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C8I7.A04(c8i7A0f2, c198619Zv);
                    return;
                }
                ((C201669ha) C273418w.A0D(a5w.A02)).A00(c207029ru, false);
                AbstractC165627oS.A0f(a5w.A04).A09(effectItem, bool, z3);
            }
            C8JB c8jbA0h = AbstractC165627oS.A0h(a5w.A07);
            if (!z) {
                c8jbA0h.A03 = C8I3.AVATAR_EFFECT;
                return;
            }
            c8jbA0h.A03 = C8I3.AVATAR_EFFECT;
            C1918191y c1918191y = (C1918191y) C273418w.A0D(c8jbA0h.A0W);
            if (!AbstractC165637oT.A1a(c8jbA0h.A0F)) {
                C273418w c273418w = c1918191y.A01;
                C273418w.A0C(c273418w).markerStart(51970049);
                C273418w.A0C(c273418w).markerAnnotate(51970049, Property.SYMBOL_Z_ORDER_SOURCE, "AVATAR_DRAWER");
            }
            AbstractC165627oS.A0m(c8jbA0h.A0g).BfP("AVATAR_DRAWER");
            c8jbA0h.A0N("AVATAR_DRAWER");
            c8jbA0h.A0I(C8JC.A04);
        }
    }

    public static final void A03(C207029ru c207029ru, A5W a5w, Boolean bool, boolean z, boolean z2, boolean z3) {
        InterfaceC21939Acy c21150AAg;
        C8I7 c8i7A0f = AbstractC165627oS.A0f(a5w.A04);
        Integer numA00 = C8I7.A00(c8i7A0f);
        c8i7A0f.A04 = numA00;
        if (numA00 == C0RG.A0N || AbstractC165607oQ.A1b(AbstractC165627oS.A0O(a5w.A05).A07(C8I3.AVATAR_SDK_PRESETS))) {
            A02(c207029ru, a5w, bool, z, z2, z3);
            if (AbstractC165607oQ.A1b(AbstractC165627oS.A0O(a5w.A05).A07(C8I3.AVATAR_SDK_PRESETS))) {
                return;
            } else {
                c21150AAg = C21152AAi.A00;
            }
        } else {
            c21150AAg = new C21150AAg(c207029ru, a5w, bool, z, z2, z3);
        }
        a5w.A00(c21150AAg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A04(Context context, C207029ru c207029ru, Boolean bool, boolean z, boolean z2, boolean z3, boolean z4) {
        InterfaceC22095Afd interfaceC22095Afd;
        C24750yX.A0I(context, c207029ru);
        final AXJ axj = new AXJ(c207029ru, this, bool, z, z2, z3, z4);
        final AYF ayf = AYF.A00;
        C24750yX.A0G(ayf, 2);
        if ((context instanceof InterfaceC22095Afd) && (interfaceC22095Afd = (InterfaceC22095Afd) context) != null && interfaceC22095Afd.D8i()) {
            interfaceC22095Afd.DA2(EnumC39896Iwf.A04, new Runnable() { // from class: X.APw
                public static final String __redex_internal_original_name = "AvatarInRtcPresetHelper$sam$java_lang_Runnable$0";

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    axj.invoke();
                }
            }, new Runnable() { // from class: X.APw
                public static final String __redex_internal_original_name = "AvatarInRtcPresetHelper$sam$java_lang_Runnable$0";

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    ayf.invoke();
                }
            });
            return;
        }
        A01(c207029ru, this, bool, z, z2, z3);
        if (z4) {
            AbstractC165617oR.A0N(this.A01).A0A(C0RG.A00);
        }
    }
}
