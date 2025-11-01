package com.facebook.messaging.montage.model.art;

import com.facebook.messaging.font.FontAsset;
import java.util.Locale;
import p000X.AbstractC36434HSp;
import p000X.C18N;
import p000X.C58462jc;
import p000X.EnumC32439FKg;
import p000X.FKG;
import p000X.HT4;

/* loaded from: classes7.dex */
public final class TextAsset extends LazyArtAsset {
    public int A00;
    public FontAsset A01;
    public FKG A02;
    public EnumC32439FKg A03;
    public String A04;

    public FontAsset A05() {
        Object obj;
        String strA0l;
        String strA0t;
        String strA0o;
        if (!super.A04 || (obj = super.A03) == null) {
            return this.A01;
        }
        HT4 ht4A0J = C18N.A0J((HT4) obj, C58462jc.class, -1777944483, 314273459);
        if (ht4A0J == null || (strA0l = ht4A0J.A0l()) == null || (strA0t = ht4A0J.A0t(351608024)) == null || (strA0o = ht4A0J.A0o()) == null) {
            return null;
        }
        return new FontAsset(strA0l, strA0t, strA0o);
    }

    public FKG A06() {
        Object obj;
        return (!super.A04 || (obj = super.A03) == null) ? this.A02 : "dominant_color_of_sticker".equalsIgnoreCase(((HT4) obj).A0t(2051717984)) ? FKG.DOMINANT_COLOR_OF_STICKER : FKG.CLEAR;
    }

    public EnumC32439FKg A07() {
        Object obj = super.A03;
        if (obj == null) {
            return this.A03;
        }
        String strA0t = ((HT4) obj).A0t(-1037551860);
        if (strA0t != null) {
            String lowerCase = strA0t.toLowerCase(Locale.US);
            switch (lowerCase.hashCode()) {
                case -237854632:
                    if (lowerCase.equals(AbstractC36434HSp.A00(57))) {
                        return EnumC32439FKg.USER_PROMPT;
                    }
                    break;
                case 3560141:
                    if (lowerCase.equals("time")) {
                        return EnumC32439FKg.TIME;
                    }
                    break;
                case 1782483940:
                    if (lowerCase.equals("user_location_picker")) {
                        return EnumC32439FKg.USER_LOCATION_PICKER;
                    }
                    break;
            }
        }
        return EnumC32439FKg.REGULAR;
    }
}
