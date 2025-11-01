package p000X;

import android.graphics.Matrix;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.editing.photo.image.MultimediaEditorPhotoImageViewer;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.messaging.photos.editing.photolayer.PhotoLayer;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KD2 implements InterfaceC44290KuB {
    public FbUserSession A00;
    public C273418w A01;
    public C42041JuR A02;
    public InterfaceC44556Kyc A03;
    public InterfaceC44289KuA A04;
    public InterfaceC36407HRh A05;
    public InterfaceC44621Kzf A06;

    public static JZM A00(J8Q j8q) {
        return j8q.A00.A1L.A0G.Al3();
    }

    public static void A01(AbstractC41979JtA abstractC41979JtA) {
        J8Q j8q = abstractC41979JtA.A05;
        abstractC41979JtA.A0I(j8q.A00.A1G.A04(), j8q.A00.A1L.A0G.Al3());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArrayList A02() {
        ImmutableList immutableListM410of;
        Matrix matrix;
        C37229Hkt c37229Hkt;
        C42041JuR c42041JuR = this.A02;
        int iA00 = C42041JuR.A00(c42041JuR);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i = 0; i < iA00; i++) {
            CompositionInfo compositionInfo = c42041JuR.A0n.A01(i).A07;
            if (compositionInfo != null) {
                arrayListA0t.add(compositionInfo);
            }
        }
        InterfaceC36407HRh interfaceC36407HRh = this.A05;
        if (interfaceC36407HRh.BWd() || interfaceC36407HRh.Ba8()) {
            arrayListA0t.addAll(interfaceC36407HRh.Al7());
        }
        if (!this.A04.BYg()) {
            Integer num = C0RG.A0u;
            Integer num2 = C0RG.A0N;
            arrayListA0t.add(new CompositionInfo(num, num2, JEL.A00(num2), null, null, null, null, null, null, null, -1, 0, 0, 0, 0, 0, -1, -1, -1, 0, -1));
        }
        C39191IiG c39191IiG = c42041JuR.A0l;
        if (c39191IiG != null && c39191IiG.A0W()) {
            arrayListA0t.add(c42041JuR.A0S());
        }
        if (c42041JuR.A14()) {
            arrayListA0t.add(new CompositionInfo(C0RG.A0u, C0RG.A0N, JEL.A00(C0RG.A0j), null, null, null, null, null, null, null, -1, 0, 0, 0, 0, 0, -1, -1, -1, 0, -1));
        }
        if (this.A06.Bca()) {
            Integer num3 = C0RG.A0u;
            arrayListA0t.add(new CompositionInfo(num3, C0RG.A0N, JEL.A00(num3), null, null, null, null, null, null, null, -1, 0, 0, 0, 0, 0, -1, -1, -1, 0, -1));
        }
        C39192IiH c39192IiH = c42041JuR.A0m;
        if (c39192IiH == null || (c37229Hkt = c39192IiH.A01) == null) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            ViewOnTouchListenerC37125Hiw viewOnTouchListenerC37125Hiw = c37229Hkt.A00;
            if (viewOnTouchListenerC37125Hiw == null) {
                C24750yX.A0O("doodleDrawable");
                throw C0RU.createAndThrow();
            }
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator it = viewOnTouchListenerC37125Hiw.A09.iterator();
            while (it.hasNext()) {
                builder.add((Object) ((InterfaceC44524Ky6) ((C82663sU) it.next()).A00).AYs());
            }
            immutableListM410of = C1C4.A01(builder);
        }
        arrayListA0t.addAll(immutableListM410of);
        InterfaceC44619Kzd interfaceC44619KzdA0V = c42041JuR.A0a.A0V();
        if ((interfaceC44619KzdA0V instanceof MultimediaEditorPhotoImageViewer) && ((Layer) interfaceC44619KzdA0V).A07() && (matrix = interfaceC44619KzdA0V.BNo().getMatrix()) != null) {
            arrayListA0t.add(new CompositionInfo(C0RG.A0u, C0RG.A0N, null, null, null, matrix.toShortString(), null, null, null, null, -1, 0, 0, 0, 0, 0, -1, -1, -1, 0, -1));
        }
        return arrayListA0t;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e0  */
    @Override // p000X.InterfaceC44290KuB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JZM Al3() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        EnumC39799Iv6 enumC39799Iv6;
        InterfaceC36407HRh interfaceC36407HRh = this.A05;
        boolean zBWd = interfaceC36407HRh.BWd();
        InterfaceC44621Kzf interfaceC44621Kzf = this.A06;
        boolean zIsVisible = interfaceC44621Kzf.isVisible();
        boolean zBRE = interfaceC44621Kzf.BRE();
        C42041JuR c42041JuR = this.A02;
        boolean zA10 = c42041JuR.A10();
        boolean zBa8 = interfaceC36407HRh.Ba8();
        C39192IiH c39192IiH = c42041JuR.A0m;
        if (c39192IiH != null) {
            z = c39192IiH.A0W();
        }
        C39191IiG c39191IiG = c42041JuR.A0l;
        if (c39191IiG != null) {
            z2 = c39191IiG.A0W();
        }
        EnumC39851Ivw enumC39851Ivw = c42041JuR.A0s;
        c42041JuR.A0n.A03(PhotoLayer.class).size();
        InterfaceC44556Kyc interfaceC44556Kyc = this.A03;
        int iB5O = interfaceC44556Kyc.B5O();
        Integer numBN9 = interfaceC44556Kyc.BN9();
        if (zBRE || iB5O == 2) {
            z3 = true;
        } else {
            z3 = false;
            if (numBN9 == C0RG.A0C) {
            }
        }
        if (!zIsVisible && !zBWd) {
            if (zA10 || z) {
                ArrayList arrayListA02 = A02();
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put(ECE.A00(59), GR0.A02(AnonymousClass001.A0v(AbstractC12100Xa.A0j(arrayListA02))));
                HashMap map = new HashMap(mapA0w);
                map.put("editing_mode", enumC39851Ivw.toString());
                map.put("has_background_set", String.valueOf(z3));
                map.put("is_doodling_present", String.valueOf(z));
                map.put("is_editing_present", String.valueOf(zA10));
                map.put("is_editor_visible", String.valueOf(zIsVisible));
                map.put("is_effect_applied", String.valueOf(zBWd));
                map.put("is_postcap_effect_applied", String.valueOf(zBa8));
                map.put("is_color_adjustment_present", String.valueOf(z2));
                C1079354x.A00((C1079354x) C273418w.A0D(this.A01), "montage_bad_editing_state", map);
                if (zA10) {
                }
            }
            if (zBa8) {
            }
        } else if (zA10) {
            if (zBa8) {
                z4 = this.A04.BYg() ? false : true;
            }
        }
        C24750yX.A0F(enumC39851Ivw);
        C24750yX.A0G(enumC39851Ivw, 7);
        if (z && !z4) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (zIsVisible || zBWd) {
            enumC39799Iv6 = z3 ? EnumC39799Iv6.A05 : (z4 || zBWd) ? EnumC39799Iv6.A04 : EnumC39799Iv6.A03;
            if (zIsVisible && ((z4 || z || zBWd) && enumC39799Iv6 == EnumC39799Iv6.A03)) {
                throw AnonymousClass001.A0P("Check failed.");
            }
        } else {
            enumC39799Iv6 = EnumC39799Iv6.A02;
        }
        JZM jzm = new JZM();
        jzm.A00 = enumC39799Iv6;
        jzm.A01 = enumC39851Ivw;
        jzm.A02 = z;
        jzm.A03 = z4;
        jzm.A04 = zBWd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jzm;
    }
}
