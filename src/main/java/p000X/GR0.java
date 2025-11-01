package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes7.dex */
public abstract class GR0 {
    public static final int A00(C6HV c6hv) {
        C24750yX.A0G(c6hv, 0);
        switch (c6hv.ordinal()) {
            case 1:
                return 4;
            case 2:
                return 1;
            case 3:
                return 0;
            case 31:
            case 32:
                return 2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return 3;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return 18;
            case 69:
                return 25;
            default:
                return 999;
        }
    }

    public static final ImmutableMap A01(C5QV c5qv, MontageCard montageCard, String str, String str2, boolean z) {
        String strA0y = str2;
        C24750yX.A0G(strA0y, 3);
        C24750yX.A0C(RegularImmutableMap.A03);
        if (!AbstractC18130li.A0V(strA0y, "{", false)) {
            strA0y = AbstractC10760Rg.A0y("{\"r\":\"", strA0y, "\",\"u\":", z ? "548653741981572" : "", '}');
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(montageCard.A03);
        sbA0k.append(':');
        return ImmutableMap.m428of((Object) "ld", (Object) strA0y, (Object) "montage_viewer", (Object) AnonymousClass001.A0e(montageCard.A0G, sbA0k), (Object) AbstractC76793hO.A00(189), (Object) str, (Object) "contacts_tab", (Object) (z ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT), (Object) "montage_reply_type", (Object) (c5qv != null ? c5qv.toString() : ""));
    }

    public static final String A02(ArrayList arrayList) {
        int i;
        int i2;
        C38941mF c38941mF = C38941mF.A00;
        C77173i9 c77173i9 = new C77173i9(c38941mF);
        Iterator itA0z = C18N.A0z(arrayList);
        while (itA0z.hasNext()) {
            CompositionInfo compositionInfo = (CompositionInfo) C18N.A0o(itA0z);
            C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w.A0r("application", AbstractC33178FlF.A00(compositionInfo.A0C));
            c2l6A0w.A0r("art_picker_source", AbstractC33177FlE.A00(compositionInfo.A0B));
            c2l6A0w.A0r("art_id", compositionInfo.A0D);
            int i3 = compositionInfo.A00;
            if (i3 != -1) {
                c2l6A0w.A0n("carousel_index", i3);
            }
            String str = compositionInfo.A0E;
            if (str != null) {
                c2l6A0w.A0r("doodle_brush", str);
                if (str.equals("PEN") && (i2 = compositionInfo.A05) != 0) {
                    String hexString = Integer.toHexString(i2);
                    C24750yX.A0C(hexString);
                    c2l6A0w.A0r("doodle_color", AbstractC93754aD.A0t(hexString));
                }
                if (str.equals("EMOJI") && (i = compositionInfo.A06) != -1) {
                    String hexString2 = Integer.toHexString(i);
                    C24750yX.A0C(hexString2);
                    c2l6A0w.A0r("doodle_emoji", AbstractC93754aD.A0t(hexString2));
                }
                int i4 = compositionInfo.A07;
                if (i4 != -1) {
                    c2l6A0w.A0n("doodle_width", i4);
                }
            }
            int i5 = compositionInfo.A09;
            if (i5 != 0) {
                String hexString3 = Integer.toHexString(i5);
                C24750yX.A0C(hexString3);
                c2l6A0w.A0r("text_color", AbstractC93754aD.A0t(hexString3));
            }
            if (!TextUtils.isEmpty(compositionInfo.A0L)) {
                c2l6A0w.A0r("text_style", compositionInfo.A0L);
            }
            int i6 = compositionInfo.A0A;
            if (i6 != -1) {
                c2l6A0w.A0n("text_length", i6);
            }
            if (!TextUtils.isEmpty(compositionInfo.A0K)) {
                c2l6A0w.A0r("smart_sticker_style", compositionInfo.A0K);
            }
            if (!TextUtils.isEmpty(compositionInfo.A0F)) {
                c2l6A0w.A0r("interactive_sticker_style", compositionInfo.A0F);
            }
            if (compositionInfo.A08 != -1) {
                c2l6A0w.A0n("color_adjustment_brightness", compositionInfo.A01);
                c2l6A0w.A0n("color_adjustment_contrast", compositionInfo.A02);
                c2l6A0w.A0n("color_adjustment_saturation", compositionInfo.A03);
                c2l6A0w.A0n("color_adjustment_temperature", compositionInfo.A04);
            }
            String str2 = compositionInfo.A0J;
            if (!Platform.stringIsNullOrEmpty(str2)) {
                c2l6A0w.A0r(AbstractC93724aA.A00(456), str2);
            }
            String str3 = compositionInfo.A0I;
            if (!Platform.stringIsNullOrEmpty(str3)) {
                c2l6A0w.A0r(TraceFieldType.RequestID, str3);
            }
            if (!TextUtils.isEmpty(compositionInfo.A0H)) {
                c2l6A0w.A0r("photo_sticker_shape", compositionInfo.A0H);
            }
            String str4 = compositionInfo.A0G;
            if (str4 != null) {
                c2l6A0w.A0r("media_matrix", str4);
            }
            c77173i9.A0h(c2l6A0w);
        }
        return C24750yX.A03(c77173i9);
    }

    public static final HashMap A03(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        HashMap mapA0w = AnonymousClass001.A0w();
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("art_overlay");
        if (parcelableArrayList != null) {
            mapA0w.put("composition_info", A02(parcelableArrayList));
        }
        String string = bundle.getString("montage_background_color");
        if (string != null && string.length() != 0) {
            mapA0w.put("background_color", string);
        }
        String string2 = bundle.getString("montage_composer_entry_point");
        if (string2 != null && string2.length() != 0) {
            mapA0w.put("entry_point", string2);
        }
        String string3 = bundle.getString("composition_session_id");
        if (string3 != null && string3.length() != 0) {
            mapA0w.put("composition_session_id", string3);
        }
        return mapA0w;
    }
}
