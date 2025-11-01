package p000X;

import com.facebook.composer.media.ComposerMedia;
import com.facebook.inspiration.imagetovideo.model.VideoConversionConfiguration;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.ipc.media.data.MimeType;
import com.facebook.video.creativeediting.model.VideoCreativeEditingData;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.regex.Pattern;

/* renamed from: X.QoI */
/* loaded from: classes10.dex */
public abstract class AbstractC54084QoI {
    public static final Pattern A00 = Pattern.compile(Pattern.quote("screenshot"), 2);

    public static final long A00(ComposerMedia composerMedia) {
        VideoCreativeEditingData videoCreativeEditingData;
        VideoConversionConfiguration videoConversionConfiguration;
        MediaData mediaDataA01;
        if (A03(composerMedia)) {
            if (composerMedia == null || (mediaDataA01 = composerMedia.A01()) == null) {
                return 0L;
            }
            return mediaDataA01.videoDurationMs;
        }
        if (!A02(composerMedia) || composerMedia == null || (videoCreativeEditingData = composerMedia.A0M) == null || (videoConversionConfiguration = videoCreativeEditingData.A04) == null) {
            return 0L;
        }
        return videoConversionConfiguration.A01;
    }

    public static final boolean A01(ComposerMedia composerMedia) {
        MediaData mediaDataA01;
        return ((composerMedia == null || (mediaDataA01 = composerMedia.A01()) == null) ? null : mediaDataA01.type) == PeB.A03;
    }

    public static final boolean A02(ComposerMedia composerMedia) {
        VideoCreativeEditingData videoCreativeEditingData;
        VideoConversionConfiguration videoConversionConfiguration;
        return (composerMedia == null || (videoCreativeEditingData = composerMedia.A0M) == null || (videoConversionConfiguration = videoCreativeEditingData.A04) == null || videoConversionConfiguration.A02 <= 0 || videoConversionConfiguration.A01 <= 0) ? false : true;
    }

    public static final boolean A03(ComposerMedia composerMedia) {
        MediaData mediaDataA01;
        return ((composerMedia == null || (mediaDataA01 = composerMedia.A01()) == null) ? null : mediaDataA01.type) == PeB.A04;
    }

    public static final boolean A04(ImmutableList immutableList) {
        MediaData mediaDataA01;
        C24750yX.A0G(immutableList, 0);
        if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                ComposerMedia composerMedia = (ComposerMedia) it.next();
                if (((composerMedia == null || (mediaDataA01 = composerMedia.A01()) == null) ? null : mediaDataA01.type) == PeB.A04 && C24750yX.areEqual(MimeType.A03, composerMedia.A01().mimeType)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean A05(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                if (A01((ComposerMedia) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean A06(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        return A05(immutableList) && !A0B(immutableList);
    }

    public static final boolean A07(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                if (A02((ComposerMedia) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean A08(ImmutableList immutableList) {
        if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                if (A00.matcher(((ComposerMedia) it.next()).A01().A03().toString()).find()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean A09(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        return immutableList.size() == 1 && A04(immutableList);
    }

    public static final boolean A0A(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        return immutableList.size() == 1 && A0B(immutableList);
    }

    public static final boolean A0B(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (A03((ComposerMedia) next)) {
                return next != null;
            }
        }
        return false;
    }

    public static final boolean A0C(ImmutableList immutableList, long j) {
        if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                MediaData mediaDataA01 = ((ComposerMedia) it.next()).A01();
                if (mediaDataA01.type == PeB.A04 && mediaDataA01.videoDurationMs > j) {
                    return true;
                }
            }
        }
        return false;
    }
}
