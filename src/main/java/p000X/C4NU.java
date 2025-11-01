package p000X;

import com.facebook.video.engine.api.VideoDataSource;

/* renamed from: X.4NU, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4NU {
    public static final C45V A00(VideoDataSource videoDataSource) {
        C45V c45v = new C45V();
        if (videoDataSource != null) {
            c45v.A03 = videoDataSource.A07;
            c45v.A02 = videoDataSource.A06;
            c45v.A01 = videoDataSource.A05;
            c45v.A07 = videoDataSource.A0B;
            c45v.A08 = videoDataSource.A0C;
            c45v.A04 = videoDataSource.A08;
            c45v.A05 = videoDataSource.A09;
            c45v.A06 = videoDataSource.A0A;
        }
        return c45v;
    }
}
