package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pfp {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pfp[] A01;
    public static final Pfp A02;
    public static final Pfp A03;
    public static final Pfp A04;
    public static final Pfp A05;
    public static final Pfp A06;
    public static final Pfp A07;
    public static final Pfp A08;
    public static final Pfp A09;
    public static final Pfp A0A;
    public static final Pfp A0B;
    public static final Pfp A0C;
    public static final Pfp A0D;
    public static final Pfp A0E;
    public static final Pfp A0F;
    public final String value;

    static {
        Pfp pfp = new Pfp("CODEC_VIDEO_VP8", 0, "video/x-vnd.on2.vp8");
        A0E = pfp;
        Pfp pfp2 = new Pfp("CODEC_VIDEO_VP9", 1, "video/x-vnd.on2.vp9");
        A0F = pfp2;
        Pfp pfp3 = new Pfp("CODEC_VIDEO_H264", 2, "video/avc");
        A0B = pfp3;
        Pfp pfp4 = new Pfp("CODEC_VIDEO_HEVC", 3, "video/hevc");
        A0C = pfp4;
        Pfp pfp5 = new Pfp("CODEC_VIDEO_AV1", 4, "video/av01");
        A09 = pfp5;
        Pfp pfp6 = new Pfp("CODEC_VIDEO_MPEG4", 5, "video/mp4v-es");
        A0D = pfp6;
        Pfp pfp7 = new Pfp("CODEC_VIDEO_H263", 6, "video/3gpp");
        A0A = pfp7;
        Pfp pfp8 = new Pfp("CODEC_AUDIO_AMR_NB", 7, "audio/3gpp");
        A04 = pfp8;
        Pfp pfp9 = new Pfp("CODEC_AUDIO_AMR_WB", 8, "audio/amr-wb");
        A05 = pfp9;
        Pfp pfp10 = new Pfp("CODEC_AUDIO_MP3", 9, "audio/mpeg");
        A06 = pfp10;
        Pfp pfp11 = new Pfp("CODEC_AUDIO_AAC", 10, "audio/mp4a");
        A03 = pfp11;
        Pfp pfp12 = new Pfp("CODEC_ANDROID_AUDIO_AAC", 11, "audio/mp4a-latm");
        A02 = pfp12;
        Pfp pfp13 = new Pfp("CODEC_AUDIO_VORBIS", 12, "audio/vorbis");
        A07 = pfp13;
        Pfp pfp14 = new Pfp("CODEC_FFMPEG_VIDEO_MPEG4", 13, "video/mp4");
        A08 = pfp14;
        Pfp[] pfpArr = {pfp, pfp2, pfp3, pfp4, pfp5, pfp6, pfp7, pfp8, pfp9, pfp10, pfp11, pfp12, pfp13, pfp14, new Pfp("CODEC_AUDIO_RAW", 14, "audio/raw")};
        A01 = pfpArr;
        A00 = AbstractC269016z.A00(pfpArr);
    }

    public Pfp(String str, int i, String str2) {
        this.value = str2;
    }

    public static Pfp valueOf(String str) {
        return (Pfp) Enum.valueOf(Pfp.class, str);
    }

    public static Pfp[] values() {
        return (Pfp[]) A01.clone();
    }
}
