package p000X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

@Deprecated(message = "prefer using [MediaResourceSendSource]")
/* renamed from: X.5VT */
/* loaded from: classes4.dex */
public final class C5VT extends Enum {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ C5VT[] A02;
    public static final C5VT A03;
    public static final C5VT A04;
    public static final C5VT A05;
    public static final C5VT A06;
    public static final C5VT A07;
    public static final C5VT A08;
    public static final C5VT A09;
    public static final C5VT A0A;
    public static final C5VT A0B;
    public static final C5VT A0C;
    public static final C5VT A0D;
    public static final C5VT A0E;
    public static final C5VT A0F;
    public static final C5VT A0G;
    public static final C5VT A0H;
    public static final C5VT A0I;
    public static final C5VT A0J;
    public static final C5VT A0K;
    public static final C5VT A0L;
    public static final C5VT A0M;
    public static final C5VT A0N;
    public static final C5VT A0O;
    public static final C5VT A0P;
    public static final C5VT A0Q;
    public static final C5VT A0R;
    public static final C5VT A0S;
    public static final C5VT A0T;
    public static final C5VT A0U;
    public static final C5VT A0V;
    public static final C5VT A0W;
    public final String DBSerialValue;
    public final boolean isVideoMailSource;

    static {
        C5VT c5vt = new C5VT("UNSPECIFIED", 0, "unspecified");
        A0S = c5vt;
        C5VT c5vt2 = new C5VT("KEYBOARD", 1, "keyboard");
        A0C = c5vt2;
        C5VT c5vt3 = new C5VT("MONTAGE", 2, "montage");
        A0G = c5vt3;
        C5VT c5vt4 = new C5VT("MONTAGE_BACK", 3, "montageback");
        A0H = c5vt4;
        C5VT c5vt5 = new C5VT("MONTAGE_FRONT", 4, "montagefront");
        A0L = c5vt5;
        C5VT c5vt6 = new C5VT("MONTAGE_CAMERA", 5, "montagecamera");
        A0I = c5vt6;
        C5VT c5vt7 = new C5VT("MONTAGE_CAMERA_BACK", 6, "montagecameraback");
        A0J = c5vt7;
        C5VT c5vt8 = new C5VT("MONTAGE_CAMERA_FRONT", 7, "montagecamerafront");
        A0K = c5vt8;
        C5VT c5vt9 = new C5VT("CONTENT_SEARCH", 8, "content_search");
        A09 = c5vt9;
        C5VT c5vt10 = new C5VT("MEDIA_PICKER", 9, "mediapicker");
        A0D = c5vt10;
        C5VT c5vt11 = new C5VT("CAMERA", 10, "camera");
        A05 = c5vt11;
        C5VT c5vt12 = new C5VT("AUDIO", 11, "audio");
        A04 = c5vt12;
        C5VT c5vt13 = new C5VT("VOICE_CLIP", 12, "voiceclip");
        A0W = c5vt13;
        C5VT c5vt14 = new C5VT("COMPOSER_LONGPRESS", 13, "composer_longpress");
        A08 = c5vt14;
        C5VT c5vt15 = new C5VT("VIDEO_STICKER", 14, "videosticker");
        A0V = c5vt15;
        C5VT c5vt16 = new C5VT("VIDEO", 15, "video");
        A0T = c5vt16;
        C5VT c5vt17 = new C5VT("TRIMMED_VIDEO", 16, "trimmedvideo");
        A0R = c5vt17;
        C5VT c5vt18 = new C5VT("SHARE", 17, "share");
        A0P = c5vt18;
        C5VT c5vt19 = new C5VT("SHARED_MEDIA", 18, "shared_media");
        A0Q = c5vt19;
        C5VT c5vt20 = new C5VT("ATTACHED_MEDIA", 19, "attached_media");
        A03 = c5vt20;
        C5VT c5vt21 = new C5VT("FORWARD", 20, "forward");
        A0A = c5vt21;
        C5VT c5vt22 = new C5VT("GALLERY", 21, "gallery");
        A0B = c5vt22;
        C5VT c5vt23 = new C5VT("QUICKCAM_FRONT", 22, "quickcamfront");
        A0O = c5vt23;
        C5VT c5vt24 = new C5VT("QUICKCAM_BACK", 23, "quickcamback");
        A0N = c5vt24;
        C5VT c5vt25 = new C5VT("CAMERACORE_FRONT", 24, "cameracorefront");
        A07 = c5vt25;
        C5VT c5vt26 = new C5VT("CAMERACORE_BACK", 25, "cameracoreback");
        A06 = c5vt26;
        C5VT c5vt27 = new C5VT("MEDIA_PICKER_GALLERY", 26, "mediapicker_gallery");
        A0E = c5vt27;
        C5VT c5vt28 = new C5VT("MEDIA_VIEWER_EDITOR", 27, "media_viewer_editor");
        A0F = c5vt28;
        C5VT c5vt29 = new C5VT("PAGE_SAVED_REPLY", 28, "page_saved_reply");
        A0M = c5vt29;
        C5VT c5vt30 = new C5VT("VIDEO_MMS", 29, "video_mms");
        A0U = c5vt30;
        C5VT[] c5vtArr = new C5VT[30];
        System.arraycopy(new C5VT[]{c5vt, c5vt2, c5vt3, c5vt4, c5vt5, c5vt6, c5vt7, c5vt8, c5vt9, c5vt10, c5vt11, c5vt12, c5vt13, c5vt14, c5vt15, c5vt16, c5vt17, c5vt18, c5vt19, c5vt20, c5vt21, c5vt22, c5vt23, c5vt24, c5vt25, c5vt26, c5vt27}, 0, c5vtArr, 0, 27);
        System.arraycopy(new C5VT[]{c5vt28, c5vt29, c5vt30}, 0, c5vtArr, 27, 3);
        A02 = c5vtArr;
        A01 = AbstractC269016z.A00(c5vtArr);
        A00 = AnonymousClass016.A01(C5VU.A00);
    }

    public C5VT(String str, int i, String str2) {
        super(str, i);
        this.DBSerialValue = str2;
    }

    public static C5VT valueOf(String str) {
        return (C5VT) Enum.valueOf(C5VT.class, str);
    }

    public static C5VT[] values() {
        return (C5VT[]) A02.clone();
    }

    public final boolean A00() {
        return this == A0N || this == A0O;
    }
}
