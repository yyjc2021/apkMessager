package p000X;

import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.6K9 */
/* loaded from: classes4.dex */
public abstract class C6K9 {
    public static C6KA A00(C132016Je c132016Je, HeroPlayerSetting heroPlayerSetting, boolean z) {
        final C6KA c54279QzZ;
        String str;
        boolean z2 = heroPlayerSetting.addMetaDav1dMediaCodecInfo;
        boolean z3 = heroPlayerSetting.alwaysPrioritizeHardwareDecoder;
        boolean z4 = heroPlayerSetting.prioritizeAv1PlatformDecoder || (c132016Je != null && c132016Je.A0o);
        boolean z5 = heroPlayerSetting.removeLibGav1FromDecoderList;
        boolean z6 = heroPlayerSetting.removeAv1DecodersExceptDav1d;
        C115445br c115445br = heroPlayerSetting.gen;
        boolean z7 = c115445br.enable_prioritize_codec_fallback_recovery;
        int i = (int) c115445br.video_decoder_error_count_threshold;
        HashMap map = heroPlayerSetting.blockListedHardwareDecoderMap;
        boolean z8 = c132016Je != null && c132016Je.A14;
        if (z) {
            if (heroPlayerSetting.prioritizeAv1HardwareDecoder) {
                str = "video/av01";
                c54279QzZ = new C54279QzZ(str, map, z2, z5, z6, z3, z4);
            } else {
                c54279QzZ = new C54278QzY(z2, z5, z6, z3, z4);
            }
        } else if (z3) {
            str = null;
            z3 = true;
            c54279QzZ = new C54279QzZ(str, map, z2, z5, z6, z3, z4);
        } else {
            c54279QzZ = C6KA.A00;
            c54279QzZ.getClass();
        }
        return (z7 && z8) ? new C6KA() { // from class: X.QzX
            @Override // p000X.C6KA
            public final List Ais(String str2, boolean z9, boolean z10) {
                List listAis = c54279QzZ.Ais(str2, z9, z10);
                if (str2.contains("video") && listAis.size() > 1) {
                    LinkedList linkedList = new LinkedList(listAis);
                    linkedList.remove(0);
                    listAis = linkedList;
                }
                AbstractC103564sq.A02("MediaCodecSelectorHelper", "%s dec order (fallback order) %s", str2, listAis);
                return listAis;
            }
        } : i > 0 ? new C54276QzW(c54279QzZ) : c54279QzZ;
    }

    public static void A01(String str, List list, boolean z, boolean z2, boolean z3) {
        if ("video/av01".equals(str)) {
            if (z) {
                list.add(C116975eZ.A00(null, "meta.dav1d.av1.decoder", "video/av01", "video/av01", false, true));
            }
            if (z3) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str2 = ((C116975eZ) it.next()).A03;
                    if (str2 != null && !str2.equals("c2.android.av1-dav1d.decoder") && !str2.equals("meta.dav1d.av1.decoder")) {
                        it.remove();
                    }
                }
            }
            if (z2) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    String str3 = ((C116975eZ) it2.next()).A03;
                    if (str3 != null && str3.equals("c2.android.av1.decoder")) {
                        it2.remove();
                    }
                }
            }
        }
    }
}
