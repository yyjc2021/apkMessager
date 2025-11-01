package com.facebook.videolite.transcoder.base.composition;

import android.graphics.RectF;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.TypedParameterMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44813L6s;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50864Ofz;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C51764P1g;
import p000X.C52551PpK;
import p000X.C53754QaM;
import p000X.InterfaceC22245AiP;
import p000X.InterfaceC55544RkD;
import p000X.InterfaceC55714RnF;
import p000X.InterfaceC56155Rwu;
import p000X.InterfaceC56156Rwv;
import p000X.P33;
import p000X.P6J;
import p000X.P6K;
import p000X.P6L;
import p000X.P6M;
import p000X.P6N;
import p000X.P6O;
import p000X.P6P;
import p000X.P6Q;
import p000X.P6R;
import p000X.P6S;
import p000X.P6T;
import p000X.P6U;
import p000X.P6V;
import p000X.P6W;
import p000X.P6X;
import p000X.RB1;
import p000X.RB2;
import p000X.RB3;

/* loaded from: classes10.dex */
public abstract class MediaEffect {
    public Map A00;
    public TreeMap A01 = new TreeMap();
    public final List A02 = AnonymousClass001.A0t();

    public static void A00(MediaEffect mediaEffect, MediaEffect mediaEffect2) {
        for (C52551PpK c52551PpK : mediaEffect.A02) {
            InterfaceC56155Rwu interfaceC56155Rwu = (InterfaceC56155Rwu) c52551PpK.A02.get();
            if (interfaceC56155Rwu != null) {
                interfaceC56155Rwu.DHx(mediaEffect2, c52551PpK.A00, c52551PpK.A01);
            }
        }
    }

    public C51764P1g A01() {
        if (this instanceof P6N) {
            return ((P6N) this).A02;
        }
        if (this instanceof P6K) {
            return ((P6K) this).A07;
        }
        if (this instanceof P6X) {
            return ((P6X) this).A05;
        }
        if (this instanceof P6Q) {
            return ((P6Q) this).A01;
        }
        if (this instanceof P6V) {
            return ((P6V) this).A01;
        }
        return null;
    }

    public JSONObject A02() throws JSONException {
        JSONObject jSONObjectA15;
        String str;
        Object obj;
        String str2;
        Object objValueOf;
        JSONObject jSONObject;
        if (this instanceof P6Q) {
            P6Q p6q = (P6Q) this;
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            try {
                jSONObjectA152.put("class", "IgluMediaEffect");
            } catch (JSONException unused) {
            }
            try {
                jSONObjectA152.put("filterName", p6q.A00.getFilterName());
            } catch (JSONException unused2) {
            }
            TypedParameterMap typedParameterMapA00 = p6q.A00.A00();
            JSONObject jSONObjectA153 = AnonymousClass001.A15();
            Iterator itA10 = AnonymousClass001.A10(typedParameterMapA00.A04);
            while (itA10.hasNext()) {
                AbstractC44813L6s.A1C(itA10, jSONObjectA153);
            }
            Iterator itA102 = AnonymousClass001.A10(typedParameterMapA00.A03);
            while (itA102.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA102);
                jSONObjectA153.put(AnonymousClass001.A0j(entryA13), new JSONArray(entryA13.getValue()));
            }
            Iterator itA103 = AnonymousClass001.A10(typedParameterMapA00.A06);
            while (itA103.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA103);
                jSONObjectA153.put(AnonymousClass001.A0j(entryA132), AbstractC50864Ofz.A0F(entryA132));
            }
            Iterator itA104 = AnonymousClass001.A10(typedParameterMapA00.A00);
            while (itA104.hasNext()) {
                Map.Entry entryA133 = AnonymousClass001.A13(itA104);
                jSONObjectA153.put(AnonymousClass001.A0j(entryA133), AnonymousClass001.A1U(entryA133.getValue()));
            }
            Iterator itA105 = AnonymousClass001.A10(typedParameterMapA00.A08);
            while (itA105.hasNext()) {
                AbstractC44813L6s.A1C(itA105, jSONObjectA153);
            }
            Iterator itA106 = AnonymousClass001.A10(typedParameterMapA00.A09);
            while (itA106.hasNext()) {
                AbstractC44813L6s.A1C(itA106, jSONObjectA153);
            }
            Iterator itA107 = AnonymousClass001.A10(typedParameterMapA00.A01);
            while (itA107.hasNext()) {
                AbstractC44813L6s.A1C(itA107, jSONObjectA153);
            }
            Iterator itA108 = AnonymousClass001.A10(typedParameterMapA00.A05);
            while (itA108.hasNext()) {
                AbstractC44813L6s.A1C(itA108, jSONObjectA153);
            }
            Iterator itA109 = AnonymousClass001.A10(typedParameterMapA00.A02);
            while (itA109.hasNext()) {
                AbstractC44813L6s.A1C(itA109, jSONObjectA153);
            }
            Iterator itA1010 = AnonymousClass001.A10(typedParameterMapA00.A07);
            while (itA1010.hasNext()) {
                Map.Entry entryA134 = AnonymousClass001.A13(itA1010);
                JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
                Iterator it = ((Iterable) entryA134.getValue()).iterator();
                while (it.hasNext()) {
                    jSONArrayA12.put(new JSONArray(it.next()));
                }
                jSONObjectA153.put(AnonymousClass001.A0j(entryA134), jSONArrayA12);
            }
            str2 = "parameterMap";
            jSONObject = jSONObjectA152;
            objValueOf = jSONObjectA153;
        } else if (this instanceof P6T) {
            P6T p6t = (P6T) this;
            JSONObject jSONObjectA154 = AnonymousClass001.A15();
            try {
                jSONObjectA154.put("class", "VolumeEffect");
            } catch (JSONException unused3) {
            }
            str2 = "volumedB";
            jSONObject = jSONObjectA154;
            objValueOf = Float.valueOf(p6t.A00);
        } else if (this instanceof P6X) {
            P6X p6x = (P6X) this;
            JSONObject jSONObjectA155 = AnonymousClass001.A15();
            try {
                jSONObjectA155.put("class", "LayoutMediaEffect");
            } catch (JSONException unused4) {
            }
            try {
                jSONObjectA155.put("leftPercentage", Float.valueOf(p6x.A01));
            } catch (JSONException unused5) {
            }
            try {
                jSONObjectA155.put("topPercentage", Float.valueOf(p6x.A04));
            } catch (JSONException unused6) {
            }
            try {
                jSONObjectA155.put("scale", Float.valueOf(p6x.A03));
            } catch (JSONException unused7) {
            }
            try {
                jSONObjectA155.put("rotation", Float.valueOf(p6x.A02));
            } catch (JSONException unused8) {
            }
            try {
                jSONObjectA155.put("hflip", Boolean.valueOf(p6x.A06));
            } catch (JSONException unused9) {
            }
            try {
                jSONObjectA155.put("isVisible", Boolean.valueOf(p6x.A07));
            } catch (JSONException unused10) {
            }
            str2 = "baseScale";
            jSONObject = jSONObjectA155;
            objValueOf = Float.valueOf(p6x.A00);
        } else {
            if (!(this instanceof P6M)) {
                if (this instanceof P6L) {
                    P6L p6l = (P6L) this;
                    jSONObjectA15 = AnonymousClass001.A15();
                    try {
                        jSONObjectA15.put("class", "FbaAudioEffect");
                    } catch (JSONException unused11) {
                    }
                    str = "path";
                    obj = p6l.A00;
                } else if (this instanceof P6N) {
                    P6N p6n = (P6N) this;
                    JSONObject jSONObjectA156 = AnonymousClass001.A15();
                    try {
                        jSONObjectA156.put("class", "FadeEffect");
                    } catch (JSONException unused12) {
                    }
                    try {
                        jSONObjectA156.put("startVolumedB", Float.valueOf(p6n.A01));
                    } catch (JSONException unused13) {
                    }
                    try {
                        jSONObjectA156.put("endVolumedB", Float.valueOf(p6n.A00));
                    } catch (JSONException unused14) {
                    }
                    str2 = "timeRange";
                    jSONObject = jSONObjectA156;
                    objValueOf = p6n.A02.A03();
                } else if (this instanceof P6J) {
                    P6J p6j = (P6J) this;
                    jSONObjectA15 = AnonymousClass001.A15();
                    try {
                        jSONObjectA15.put("class", "NestedMediaEffect");
                    } catch (JSONException unused15) {
                    }
                    try {
                        jSONObjectA15.put("parentTrackName", p6j.A01);
                    } catch (JSONException unused16) {
                    }
                    str = "childTrackName";
                    obj = p6j.A00;
                } else if (this instanceof P6K) {
                    P6K p6k = (P6K) this;
                    JSONObject jSONObjectA157 = AnonymousClass001.A15();
                    try {
                        jSONObjectA157.put("class", "MaskMediaEffect");
                    } catch (JSONException unused17) {
                    }
                    try {
                        jSONObjectA157.put("shapeType", p6k.A08);
                    } catch (JSONException unused18) {
                    }
                    try {
                        jSONObjectA157.put("widthPercentage", Float.valueOf(p6k.A06));
                    } catch (JSONException unused19) {
                    }
                    try {
                        jSONObjectA157.put("heightPercentage", Float.valueOf(p6k.A04));
                    } catch (JSONException unused20) {
                    }
                    try {
                        jSONObjectA157.put("centerX", Float.valueOf(p6k.A00));
                    } catch (JSONException unused21) {
                    }
                    try {
                        jSONObjectA157.put("centerY", Float.valueOf(p6k.A01));
                    } catch (JSONException unused22) {
                    }
                    try {
                        jSONObjectA157.put("rotation", Float.valueOf(p6k.A05));
                    } catch (JSONException unused23) {
                    }
                    try {
                        jSONObjectA157.put("cornerRadius", Float.valueOf(p6k.A02));
                    } catch (JSONException unused24) {
                    }
                    try {
                        jSONObjectA157.put("featherAlpha", Float.valueOf(p6k.A03));
                    } catch (JSONException unused25) {
                    }
                    str2 = "inverted";
                    jSONObject = jSONObjectA157;
                    objValueOf = Boolean.valueOf(p6k.A09);
                } else if (this instanceof P6R) {
                    P6R p6r = (P6R) this;
                    JSONObject jSONObjectA158 = AnonymousClass001.A15();
                    try {
                        jSONObjectA158.put("class", "CropMediaEffect");
                    } catch (JSONException unused26) {
                    }
                    try {
                        jSONObjectA158.put("positionX", Float.valueOf(p6r.A01));
                    } catch (JSONException unused27) {
                    }
                    try {
                        jSONObjectA158.put("positionY", Float.valueOf(p6r.A02));
                    } catch (JSONException unused28) {
                    }
                    try {
                        jSONObjectA158.put("scale", Float.valueOf(p6r.A04));
                    } catch (JSONException unused29) {
                    }
                    try {
                        jSONObjectA158.put("rotation", Float.valueOf(p6r.A03));
                    } catch (JSONException unused30) {
                    }
                    try {
                        jSONObjectA158.put("cropAspectRatio", Float.valueOf(p6r.A00));
                    } catch (JSONException unused31) {
                    }
                    str2 = "disableCropping";
                    jSONObject = jSONObjectA158;
                    objValueOf = Boolean.valueOf(p6r.A05);
                } else {
                    if (this instanceof P6W) {
                        return AnonymousClass001.A15();
                    }
                    if (this instanceof P6V) {
                        P6V p6v = (P6V) this;
                        JSONObject jSONObjectA159 = AnonymousClass001.A15();
                        try {
                            jSONObjectA159.put("class", "AlphaMediaEffect");
                        } catch (JSONException unused32) {
                        }
                        str2 = "opacity";
                        jSONObject = jSONObjectA159;
                        objValueOf = Float.valueOf(p6v.A00);
                    } else if (this instanceof P6P) {
                        P6P p6p = (P6P) this;
                        JSONObject jSONObjectA1510 = AnonymousClass001.A15();
                        try {
                            jSONObjectA1510.put("class", "GlRendererMediaEffect");
                        } catch (JSONException unused33) {
                        }
                        InterfaceC22245AiP interfaceC22245AiP = p6p.A00;
                        if (interfaceC22245AiP == null) {
                            C24750yX.A0O("glRenderer");
                            throw C0RU.createAndThrow();
                        }
                        try {
                            jSONObjectA1510.put("GLRenderer", interfaceC22245AiP.B9p());
                        } catch (JSONException unused34) {
                        }
                        str2 = "mShouldOverrideFrameRate";
                        jSONObject = jSONObjectA1510;
                        objValueOf = Boolean.valueOf(p6p.A01);
                    } else if (this instanceof P6U) {
                        P6U p6u = (P6U) this;
                        JSONObject jSONObjectA1511 = AnonymousClass001.A15();
                        try {
                            jSONObjectA1511.put("class", "CTAudioEnhancementEffect");
                        } catch (JSONException unused35) {
                        }
                        try {
                            jSONObjectA1511.put("enhancementAmount", Float.valueOf(p6u.A00));
                        } catch (JSONException unused36) {
                        }
                        str2 = "repairAmount";
                        jSONObject = jSONObjectA1511;
                        objValueOf = Float.valueOf(p6u.A01);
                    } else if (this instanceof P6S) {
                        P6S p6s = (P6S) this;
                        JSONObject jSONObjectA1512 = AnonymousClass001.A15();
                        try {
                            jSONObjectA1512.put("class", "CTAudioEffect");
                        } catch (JSONException unused37) {
                        }
                        str2 = "processingAmount";
                        jSONObject = jSONObjectA1512;
                        objValueOf = Float.valueOf(p6s.A00);
                    } else {
                        P6O p6o = (P6O) this;
                        jSONObjectA15 = AnonymousClass001.A15();
                        try {
                            jSONObjectA15.put("class", "MediaGraphMediaEffect");
                        } catch (JSONException unused38) {
                        }
                        str = "mediaEffectType";
                        obj = p6o.A00;
                    }
                }
                jSONObjectA15.put(str, obj);
                return jSONObjectA15;
            }
            P6M p6m = (P6M) this;
            JSONObject jSONObjectA1513 = AnonymousClass001.A15();
            try {
                jSONObjectA1513.put("class", "PitchEffect");
            } catch (JSONException unused39) {
            }
            str2 = "pitch";
            jSONObject = jSONObjectA1513;
            objValueOf = Float.valueOf(p6m.A00);
        }
        jSONObject.put(str2, objValueOf);
        return jSONObject;
    }

    public void A03(C51764P1g c51764P1g) {
        if (this instanceof P6Q) {
            C24750yX.A0G(c51764P1g, 0);
            ((P6Q) this).A01 = c51764P1g;
            return;
        }
        if (this instanceof P6T) {
            return;
        }
        if (this instanceof P6X) {
            C24750yX.A0G(c51764P1g, 0);
            ((P6X) this).A05 = c51764P1g;
            return;
        }
        if ((this instanceof P6M) || (this instanceof P6L)) {
            return;
        }
        if (this instanceof P6N) {
            C24750yX.A0G(c51764P1g, 0);
            ((P6N) this).A02 = c51764P1g;
            return;
        }
        if (this instanceof P6J) {
            return;
        }
        if (this instanceof P6K) {
            C24750yX.A0G(c51764P1g, 0);
            ((P6K) this).A07 = c51764P1g;
        } else {
            if ((this instanceof P6R) || (this instanceof P6W)) {
                return;
            }
            if (this instanceof P6V) {
                C24750yX.A0G(c51764P1g, 0);
                ((P6V) this).A01 = c51764P1g;
            } else if (this instanceof P6P) {
            }
        }
    }

    public void A04(InterfaceC55544RkD interfaceC55544RkD) {
        if (this instanceof P6T) {
            return;
        }
        if (this instanceof P6K) {
            P6K p6k = (P6K) this;
            C24750yX.A0G(interfaceC55544RkD, 0);
            if (interfaceC55544RkD instanceof RB3) {
                Map map = ((RB3) interfaceC55544RkD).A01;
                Number numberA0m = C18N.A0m("shapeSize_0", map);
                p6k.A06 = numberA0m != null ? numberA0m.floatValue() : 1.0f;
                Number numberA0m2 = C18N.A0m("shapeSize_1", map);
                p6k.A04 = numberA0m2 != null ? numberA0m2.floatValue() : 1.0f;
                Number numberA0m3 = C18N.A0m("center_0", map);
                p6k.A00 = numberA0m3 != null ? numberA0m3.floatValue() : 0.5f;
                Number numberA0m4 = C18N.A0m("center_1", map);
                p6k.A01 = numberA0m4 != null ? numberA0m4.floatValue() : 0.5f;
                Number numberA0m5 = C18N.A0m("rotationDegrees", map);
                p6k.A05 = numberA0m5 != null ? numberA0m5.floatValue() : 0.0f;
                Number numberA0m6 = C18N.A0m("cornerRadius", map);
                p6k.A02 = numberA0m6 != null ? numberA0m6.floatValue() : 0.0f;
                Number numberA0m7 = C18N.A0m("featherAlpha", map);
                p6k.A03 = numberA0m7 != null ? numberA0m7.floatValue() : 0.01f;
                return;
            }
            return;
        }
        if (this instanceof P6X) {
            P6X p6x = (P6X) this;
            C24750yX.A0G(interfaceC55544RkD, 0);
            if (interfaceC55544RkD instanceof RB2) {
                p6x.A01 = 0.0f;
                p6x.A04 = 0.0f;
                p6x.A03 = 1.0f;
                p6x.A02 = 0.0f;
                return;
            }
            return;
        }
        if (this instanceof P6Q) {
            P6Q p6q = (P6Q) this;
            C24750yX.A0G(interfaceC55544RkD, 0);
            if (interfaceC55544RkD instanceof RB3) {
                Iterator itA12 = AnonymousClass001.A12(((RB3) interfaceC55544RkD).A01);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    AbstractC50863Ofy.A1L(p6q.A00, AnonymousClass001.A0j(entryA13), C18N.A00(entryA13.getValue()));
                }
                return;
            }
            return;
        }
        if (!(this instanceof P6R)) {
            if (!(this instanceof P6V)) {
                throw AnonymousClass001.A0T("Not implemented");
            }
            return;
        }
        P6R p6r = (P6R) this;
        C24750yX.A0G(interfaceC55544RkD, 0);
        if (interfaceC55544RkD instanceof RB1) {
            p6r.A01 = 0.0f;
            p6r.A02 = 0.0f;
            p6r.A04 = 1.0f;
            p6r.A03 = 0.0f;
        }
    }

    public boolean A05() {
        if (this instanceof P6T) {
            return !AnonymousClass001.A1O((((P6T) this).A00 > 1.0f ? 1 : (((P6T) this).A00 == 1.0f ? 0 : -1)));
        }
        if (this instanceof P6M) {
            return !AnonymousClass001.A1O((((P6M) this).A00 > 1.0f ? 1 : (((P6M) this).A00 == 1.0f ? 0 : -1)));
        }
        if (this instanceof P6L) {
            return true;
        }
        if (this instanceof P6N) {
            return !AnonymousClass001.A1O((((P6N) this).A01 > 1.0f ? 1 : (((P6N) this).A01 == 1.0f ? 0 : -1)));
        }
        if ((this instanceof P6J) || (this instanceof P6K) || (this instanceof P6X) || (this instanceof P6Q) || (this instanceof P6R) || (this instanceof P6W) || (this instanceof P6V) || (this instanceof P6P) || (this instanceof P6U) || (this instanceof P6S)) {
            return true;
        }
        InterfaceC56156Rwv interfaceC56156Rwv = ((P6O) this).A01;
        if (!(interfaceC56156Rwv instanceof P33)) {
            return true;
        }
        P33 p33 = (P33) interfaceC56156Rwv;
        Iterator it = p33.A08.iterator();
        while (it.hasNext()) {
            C53754QaM c53754QaM = (C53754QaM) p33.A05.get(C18P.A08(it));
            if (c53754QaM != null) {
                if (!c53754QaM.A03() && !c53754QaM.A02) {
                    RectF rectF = c53754QaM.A03;
                    RectF rectF2 = P33.A0A;
                    if (!rectF.equals(rectF2) || !c53754QaM.A04.equals(rectF2)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public boolean A06() {
        if (!(this instanceof P6T) && !(this instanceof P6M) && !(this instanceof P6L) && !(this instanceof P6N) && !(this instanceof P6J) && !(this instanceof P6K) && !(this instanceof P6X) && !(this instanceof P6Q) && !(this instanceof P6R) && !(this instanceof P6W) && !(this instanceof P6V)) {
            if (this instanceof P6P) {
                P6P p6p = (P6P) this;
                if (p6p.A01) {
                    InterfaceC22245AiP interfaceC22245AiP = p6p.A00;
                    if (interfaceC22245AiP == null) {
                        C24750yX.A0O("glRenderer");
                        throw C0RU.createAndThrow();
                    }
                    if ((interfaceC22245AiP instanceof InterfaceC55714RnF) && ((InterfaceC55714RnF) interfaceC22245AiP).BaZ()) {
                        return true;
                    }
                }
            } else if (!(this instanceof P6U) && !(this instanceof P6S)) {
                return !(((P6O) this).A01 instanceof P33);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean A07(MediaEffect mediaEffect) {
        P6V p6v;
        P6V p6v2;
        if (!(this instanceof P6T)) {
            if (this instanceof P6M) {
                P6M p6m = (P6M) this;
                if (p6m.equals(mediaEffect)) {
                    return false;
                }
                p6m.A00 = ((P6M) mediaEffect).A00;
            } else if (this instanceof P6L) {
                P6L p6l = (P6L) this;
                if (p6l.equals(mediaEffect)) {
                    return false;
                }
                p6l.A00 = ((P6L) mediaEffect).A00;
            } else if (this instanceof P6N) {
                P6N p6n = (P6N) this;
                if (p6n.equals(mediaEffect)) {
                    return false;
                }
                P6N p6n2 = (P6N) mediaEffect;
                p6n.A01 = p6n2.A01;
                p6n.A00 = p6n2.A00;
            } else if (this instanceof P6J) {
                if (!(mediaEffect instanceof P6J)) {
                    return false;
                }
            } else if (this instanceof P6K) {
                P6K p6k = (P6K) this;
                if (!(mediaEffect instanceof P6K)) {
                    return false;
                }
                P6K p6k2 = (P6K) mediaEffect;
                p6k.A08 = p6k2.A08;
                p6k.A06 = p6k2.A06;
                p6k.A04 = p6k2.A04;
                p6k.A00 = p6k2.A00;
                p6k.A01 = p6k2.A01;
                p6k.A05 = p6k2.A05;
                p6k.A02 = p6k2.A02;
                p6k.A03 = p6k2.A03;
                p6k.A09 = p6k2.A09;
                p6v2 = p6k;
                p6v = p6k2;
            } else if (this instanceof P6X) {
                P6X p6x = (P6X) this;
                if (!(mediaEffect instanceof P6X)) {
                    return false;
                }
                P6X p6x2 = (P6X) mediaEffect;
                p6x.A01 = p6x2.A01;
                p6x.A04 = p6x2.A04;
                p6x.A03 = p6x2.A03;
                p6x.A02 = p6x2.A02;
                p6x.A06 = p6x2.A06;
                p6x.A07 = p6x2.A07;
                p6x.A00 = p6x2.A00;
                p6v2 = p6x;
                p6v = p6x2;
            } else {
                if (this instanceof P6Q) {
                    P6Q p6q = (P6Q) this;
                    if (!(mediaEffect instanceof P6Q)) {
                        return false;
                    }
                    P6Q p6q2 = (P6Q) mediaEffect;
                    boolean zAreEqual = C24750yX.areEqual(p6q.A00, p6q2.A00);
                    boolean z = !zAreEqual;
                    if (zAreEqual) {
                        return z;
                    }
                    p6q.A00 = p6q2.A00.A01();
                    return z;
                }
                if (this instanceof P6R) {
                    P6R p6r = (P6R) this;
                    if (!(mediaEffect instanceof P6R)) {
                        return false;
                    }
                    P6R p6r2 = (P6R) mediaEffect;
                    p6r.A01 = p6r2.A01;
                    p6r.A02 = p6r2.A02;
                    p6r.A04 = p6r2.A04;
                    p6r.A03 = p6r2.A03;
                    p6r.A00 = p6r2.A00;
                    p6r.A05 = p6r2.A05;
                    p6v2 = p6r;
                    p6v = p6r2;
                } else {
                    if (this instanceof P6W) {
                        return false;
                    }
                    if (this instanceof P6V) {
                        P6V p6v3 = (P6V) this;
                        if (!(mediaEffect instanceof P6V)) {
                            return false;
                        }
                        P6V p6v4 = (P6V) mediaEffect;
                        p6v3.A00 = p6v4.A00;
                        p6v2 = p6v3;
                        p6v = p6v4;
                    } else {
                        if (this instanceof P6P) {
                            return false;
                        }
                        if (this instanceof P6U) {
                            P6U p6u = (P6U) this;
                            if (p6u.equals(mediaEffect)) {
                                return false;
                            }
                            P6U p6u2 = (P6U) mediaEffect;
                            p6u.A00 = p6u2.A00;
                            p6u.A01 = p6u2.A01;
                        } else {
                            if (!(this instanceof P6S)) {
                                return false;
                            }
                            P6S p6s = (P6S) this;
                            if (p6s.equals(mediaEffect)) {
                                return false;
                            }
                            p6s.A00 = ((P6S) mediaEffect).A00;
                        }
                    }
                }
            }
            return true;
        }
        P6T p6t = (P6T) this;
        if (p6t.equals(mediaEffect)) {
            return false;
        }
        P6T p6t2 = (P6T) mediaEffect;
        p6t.A00 = p6t2.A00;
        p6v2 = p6t;
        p6v = p6t2;
        ((MediaEffect) p6v2).A01 = ((MediaEffect) p6v).A01;
        return true;
    }
}
