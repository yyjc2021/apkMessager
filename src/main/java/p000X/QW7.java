package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class QW7 {
    public Map A00 = C18N.A10();

    public QW7(C54044Qmv c54044Qmv) throws IOException {
        HashMap mapA0E = c54044Qmv.A0E(PfR.A05);
        if (mapA0E != null) {
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            LinkedHashMap linkedHashMapA102 = C18N.A10();
            Iterator itA11 = AnonymousClass001.A11(mapA0E);
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (itA11.hasNext()) {
                C53778Qax c53778Qax = (C53778Qax) itA11.next();
                Iterator itA00 = C53778Qax.A00(c53778Qax);
                while (itA00.hasNext()) {
                    C52891PvD c52891PvDA0W = AbstractC50863Ofy.A0W(itA00);
                    if (c52891PvDA0W.A03(true)) {
                        i3++;
                    } else if (c52891PvDA0W.A04(true)) {
                        i++;
                    } else if (c52891PvDA0W.A04.A00 == PeT.A02) {
                        i4++;
                    } else if (c52891PvDA0W.A02()) {
                        i2++;
                    } else {
                        i6++;
                    }
                    i5++;
                    File file = c52891PvDA0W.A04.A01;
                    if (file != null) {
                        String canonicalPath = file.getCanonicalPath();
                        C18N.A1N(canonicalPath, linkedHashMapA102, C18P.A03(C18N.A0m(canonicalPath, linkedHashMapA102)) + 1);
                    }
                }
                Iterator itA1E = AbstractC50864Ofz.A1E(c53778Qax.A06);
                while (itA1E.hasNext()) {
                    if (!AbstractC18580mU.A00(((C52850PuV) itA1E.next()).A00, 1.0f)) {
                        i7++;
                    }
                }
                ECG.A1T("max_same_source_video_count", this.A00, C18P.A03((Number) AbstractC12100Xa.A0I(linkedHashMapA102.values())));
                A00(this, c53778Qax.A07, linkedHashMapA10);
            }
            if (i > 0) {
                ECG.A1T("photo_count", this.A00, i);
            }
            if (i2 > 0) {
                ECG.A1T("multi_photo_count", this.A00, i2);
            }
            if (i3 > 0) {
                ECG.A1T("gif_count", this.A00, i3);
            }
            if (i4 > 0) {
                ECG.A1T("drawable_count", this.A00, i4);
            }
            if (i5 > 0) {
                ECG.A1T("total_video_track_segment_count", this.A00, i5);
            }
            if (i6 > 0) {
                ECG.A1T("video_clip_count", this.A00, i6);
            }
            if (i7 > 0) {
                ECG.A1T("video_speed_change_count", this.A00, i7);
            }
            if (!linkedHashMapA10.keySet().isEmpty()) {
                Map map = this.A00;
                LinkedHashMap linkedHashMapA103 = C18N.A10();
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    if (!C24750yX.areEqual(entryA13.getKey(), "IgluMediaEffect")) {
                        AbstractC93754aD.A1Q(entryA13, linkedHashMapA103);
                    }
                }
                map.put("unique_video_effect_count", String.valueOf(linkedHashMapA103.keySet().size()));
                Map map2 = this.A00;
                LinkedHashMap linkedHashMapA104 = C18N.A10();
                Iterator itA102 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA102.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                    if (!C24750yX.areEqual(entryA132.getKey(), "IgluMediaEffect")) {
                        AbstractC93754aD.A1Q(entryA132, linkedHashMapA104);
                    }
                }
                map2.put("total_video_effect_count", String.valueOf(AbstractC12100Xa.A0F(linkedHashMapA104.values())));
            }
        }
        HashMap mapA0E2 = c54044Qmv.A0E(PfR.A02);
        if (mapA0E2 != null) {
            LinkedHashMap linkedHashMapA105 = C18N.A10();
            LinkedHashMap linkedHashMapA106 = C18N.A10();
            Iterator itA112 = AnonymousClass001.A11(mapA0E2);
            int i8 = 0;
            int i9 = 0;
            while (itA112.hasNext()) {
                C53778Qax c53778Qax2 = (C53778Qax) itA112.next();
                Iterator itA002 = C53778Qax.A00(c53778Qax2);
                while (itA002.hasNext()) {
                    i8++;
                    File file2 = AbstractC50863Ofy.A0W(itA002).A04.A01;
                    if (file2 != null) {
                        String canonicalPath2 = file2.getCanonicalPath();
                        C18N.A1N(canonicalPath2, linkedHashMapA106, C18P.A03(C18N.A0m(canonicalPath2, linkedHashMapA106)) + 1);
                    }
                }
                Iterator itA1E2 = AbstractC50864Ofz.A1E(c53778Qax2.A06);
                while (itA1E2.hasNext()) {
                    if (!AbstractC18580mU.A00(((C52850PuV) itA1E2.next()).A00, 1.0f)) {
                        i9++;
                    }
                }
                A00(this, c53778Qax2.A07, linkedHashMapA105);
            }
            try {
                ECG.A1T("total_audio_track_segment_count", this.A00, i8);
                ECG.A1T("unique_audio_effect_count", this.A00, linkedHashMapA105.keySet().size());
                ECG.A1T("total_audio_effect_count", this.A00, AbstractC12100Xa.A0F(linkedHashMapA105.values()));
                ECG.A1T("audio_speed_change_count", this.A00, i9);
                Number number = (Number) AbstractC12100Xa.A0I(linkedHashMapA106.values());
                ECG.A1T("max_same_source_audio_count", this.A00, number != null ? number.intValue() : 0);
            } catch (JSONException unused) {
            }
        }
    }

    public static final void A00(QW7 qw7, List list, Map map) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaEffect mediaEffectA00 = C53906QiN.A00(it);
            String strA0Z = mediaEffectA00 instanceof P6X ? "LayoutMediaEffect" : mediaEffectA00 instanceof P6T ? "VolumeEffect" : mediaEffectA00 instanceof P6M ? "PitchEffect" : mediaEffectA00 instanceof P6L ? "FbaAudioEffect" : mediaEffectA00 instanceof P6N ? "FadeEffect" : mediaEffectA00 instanceof P6J ? "NestedMediaEffect" : mediaEffectA00 instanceof P6K ? "MaskMediaEffect" : mediaEffectA00 instanceof P6Q ? AbstractC10760Rg.A0Z("IgluMediaEffect::", ((P6Q) mediaEffectA00).A00.getFilterName()) : mediaEffectA00 instanceof P6R ? "CropMediaEffect" : mediaEffectA00 instanceof P6W ? "ArMediaEffect" : mediaEffectA00 instanceof P6V ? "AlphaMediaEffect" : mediaEffectA00 instanceof P6P ? "GlRendererMediaEffect" : mediaEffectA00 instanceof P6U ? "CTAudioEnhancementEffect" : mediaEffectA00 instanceof P6S ? "CTAudioEffect" : "MediaGraphMediaEffect";
            C24750yX.A0C(strA0Z);
            C18N.A1N(strA0Z, map, C18P.A03(C18N.A0m(strA0Z, map)) + 1);
            if (mediaEffectA00 instanceof P6Q) {
                Number numberA0m = C18N.A0m("IgluMediaEffect", map);
                C18N.A1N("IgluMediaEffect", map, (numberA0m != null ? numberA0m.intValue() : 0) + 1);
            }
        }
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            Object objA0o = C18N.A0o(itA0v);
            AbstractC36436HSr.A1U(map.get(objA0o), objA0o, qw7.A00);
        }
    }
}
