package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.transition.ValueMapTransitionFilterModel;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.Iterator;

/* renamed from: X.R5y, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54440R5y implements InterfaceC55909RsB {
    public static final Q66 A00 = new Q66();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c7  */
    @Override // p000X.InterfaceC55909RsB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A5k(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
        C54356R2d c54356R2dA03;
        P32 p32;
        InterfaceC55982Rti interfaceC55982Rti;
        FilterModel filterModelAor;
        String str3;
        String str4;
        float fFloatValue;
        ValueMapTransitionFilterModel valueMapTransitionFilterModelA00;
        R71 r71A04;
        C54356R2d c54356R2dA032;
        C24750yX.A0I(c53912QiU, mediaEffect);
        C24750yX.A0G(str2, 3);
        if (mediaEffect instanceof P6O) {
            InterfaceC56156Rwv interfaceC56156Rwv = ((P6O) mediaEffect).A01;
            if ((interfaceC56156Rwv instanceof P32) && (interfaceC55982Rti = (p32 = (P32) interfaceC56156Rwv).A02) != null && (filterModelAor = interfaceC55982Rti.Aor()) != null) {
                String filterName = filterModelAor.getFilterName();
                switch (filterName.hashCode()) {
                    case -936195220:
                        str3 = "warp_transition";
                        if (filterName.equals(str3)) {
                            valueMapTransitionFilterModelA00 = AbstractC52939Pw1.A00(str3);
                            r71A04 = c53912QiU.A04(str2);
                            if (r71A04 != null && (c54356R2dA032 = c53912QiU.A03(str2)) != null) {
                                Integer num = C0RG.A0Y;
                                C24750yX.A0G(num, 3);
                                r71A04.Cz3(valueMapTransitionFilterModelA00, num, "transition_filter");
                                Q66 q66 = A00;
                                C24750yX.A0G(q66, 0);
                                c54356R2dA032.A01.remove(q66);
                                Iterator itA0z = C18N.A0z(p32.A03.A00);
                                while (true) {
                                    if (!itA0z.hasNext()) {
                                        break;
                                    } else {
                                        QKl qKl = (QKl) C18N.A0o(itA0z);
                                        if (C24750yX.areEqual(qKl.A06.getFilterName(), valueMapTransitionFilterModelA00.getFilterName())) {
                                            C54360R2h c54360R2h = new C54360R2h();
                                            c54360R2h.A00(valueMapTransitionFilterModelA00, qKl.A01, qKl.A03, qKl.A05, qKl.A04, qKl.A07);
                                            c54356R2dA032.A01.put(q66, c54360R2h);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        c54356R2dA03 = c53912QiU.A03(str2);
                        if (c54356R2dA03 != null) {
                        }
                        break;
                    case -123266003:
                        if (filterName.equals("blur_transition") && (filterModelAor instanceof ValueMapFilterModel)) {
                            ValueMapFilterModel valueMapFilterModel = (ValueMapFilterModel) filterModelAor;
                            Number numberA0j = AbstractC50863Ofy.A0j("max_blur", valueMapFilterModel.A00().A04);
                            float fFloatValue2 = numberA0j != null ? numberA0j.floatValue() : 0.0f;
                            str4 = "brightness";
                            Number numberA0j2 = AbstractC50863Ofy.A0j("brightness", valueMapFilterModel.A00().A04);
                            fFloatValue = numberA0j2 != null ? numberA0j2.floatValue() : 0.0f;
                            if (fFloatValue2 != 0.0f || fFloatValue != 0.0f) {
                                valueMapTransitionFilterModelA00 = AbstractC52939Pw1.A00("blur_transition");
                                AbstractC50863Ofy.A1L(valueMapTransitionFilterModelA00, "max_blur", fFloatValue2);
                                AbstractC50863Ofy.A1L(valueMapTransitionFilterModelA00, str4, fFloatValue);
                                r71A04 = c53912QiU.A04(str2);
                                if (r71A04 != null) {
                                    break;
                                }
                            }
                        }
                        c54356R2dA03 = c53912QiU.A03(str2);
                        if (c54356R2dA03 != null) {
                        }
                        break;
                    case 139481759:
                        str3 = "glitch_transition";
                        if (filterName.equals(str3)) {
                        }
                        c54356R2dA03 = c53912QiU.A03(str2);
                        if (c54356R2dA03 != null) {
                        }
                        break;
                    case 717581682:
                        str3 = "spin_transition";
                        if (filterName.equals(str3)) {
                        }
                        c54356R2dA03 = c53912QiU.A03(str2);
                        if (c54356R2dA03 != null) {
                        }
                        break;
                    case 1296567617:
                        if (filterName.equals("zoom_transition")) {
                            fFloatValue = 1.0f;
                            valueMapTransitionFilterModelA00 = AbstractC52939Pw1.A00("zoom_transition");
                            AbstractC50863Ofy.A1L(valueMapTransitionFilterModelA00, "max_blur", 16.0f);
                            str4 = "brightness";
                            AbstractC50863Ofy.A1L(valueMapTransitionFilterModelA00, str4, fFloatValue);
                            r71A04 = c53912QiU.A04(str2);
                            if (r71A04 != null) {
                            }
                        }
                        c54356R2dA03 = c53912QiU.A03(str2);
                        if (c54356R2dA03 != null) {
                        }
                        break;
                    case 2000782950:
                        str3 = "flare_transition";
                        if (filterName.equals(str3)) {
                        }
                        c54356R2dA03 = c53912QiU.A03(str2);
                        if (c54356R2dA03 != null) {
                        }
                        break;
                }
            } else {
                c54356R2dA03 = c53912QiU.A03(str2);
                if (c54356R2dA03 != null) {
                    Q66 q662 = A00;
                    C24750yX.A0G(q662, 0);
                    c54356R2dA03.A01.remove(q662);
                }
            }
        }
        c53912QiU.A05.A00();
    }

    @Override // p000X.InterfaceC55909RsB
    public void CoV(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
        AbstractC93754aD.A1L(c53912QiU, str2);
        C54356R2d c54356R2dA03 = c53912QiU.A03(str2);
        if (c54356R2dA03 != null) {
            Q66 q66 = A00;
            C24750yX.A0G(q66, 0);
            c54356R2dA03.A01.remove(q66);
        }
        c53912QiU.A05.A00();
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean DHz(C53912QiU c53912QiU) {
        return false;
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean isEffectSupported(MediaEffect mediaEffect) {
        C24750yX.A0G(mediaEffect, 0);
        return (mediaEffect instanceof P6O) && ((P6O) mediaEffect).A00 == EnumC52202Pfk.A09;
    }
}
