package p000X;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.lang.ref.WeakReference;

/* renamed from: X.OjV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51068OjV {
    public AbstractC51089Ojq A00;
    public final C1CI A01;
    public final WeakReference A02;

    public C51068OjV(Context context, C1CI c1ci) {
        this.A01 = c1ci;
        this.A02 = AbstractC93734aB.A1C(context);
    }

    public static void A00(RectF rectF, VideoPlayerParams videoPlayerParams, C51068OjV c51068OjV) {
        EnumC90224Ix enumC90224Ix;
        float fHeight;
        C6J3 c6j3;
        AbstractC51089Ojq abstractC51089Ojq = c51068OjV.A00;
        if (abstractC51089Ojq == null) {
            if (videoPlayerParams == null || (c6j3 = videoPlayerParams.A0b) == C6J3.AUDIO_ONLY) {
                return;
            }
            C6G1.A00().A05(AbstractC10760Rg.A0Z("SurfaceTransformer", "_applyTransformInternal"), AnonymousClass001.A0Z(c6j3, "SurfaceTarget not set for renderMode=", AnonymousClass001.A0k()), videoPlayerParams.A0u);
            return;
        }
        VideoDataSource videoDataSource = videoPlayerParams.A0a;
        if (videoDataSource == null || (enumC90224Ix = videoDataSource.A09) == null) {
            return;
        }
        View viewA05 = abstractC51089Ojq.A05();
        int measuredWidth = viewA05 != null ? viewA05.getMeasuredWidth() : 0;
        View viewA052 = c51068OjV.A00.A05();
        int measuredHeight = viewA052 != null ? viewA052.getMeasuredHeight() : 0;
        if (rectF == null) {
            rectF = videoDataSource.A04;
            rectF.getClass();
        }
        Matrix matrixA0T = AbstractC53309QBq.A00;
        RectF rectF2 = VideoDataSource.A0D;
        if (!C24750yX.areEqual(rectF2, rectF) || enumC90224Ix == EnumC90224Ix.A02) {
            matrixA0T = AbstractC36435HSq.A0T();
            int i = measuredWidth / 2;
            int i2 = measuredHeight / 2;
            float fWidth = 1.0f;
            if (C24750yX.areEqual(rectF2, rectF)) {
                fHeight = 1.0f;
            } else {
                fWidth = 1.0f / rectF.width();
                fHeight = 1.0f / rectF.height();
            }
            if (enumC90224Ix == EnumC90224Ix.A02) {
                fWidth *= -1.0f;
            }
            int iAbs = (int) (measuredHeight * Math.abs(fHeight));
            int iAbs2 = (int) (measuredWidth * Math.abs(fWidth));
            int i3 = (iAbs - measuredHeight) / 2;
            int i4 = (iAbs2 - measuredWidth) / 2;
            int i5 = (int) (rectF.top * iAbs);
            int i6 = (int) (rectF.left * iAbs2);
            matrixA0T.preScale(fWidth, fHeight, i, i2);
            matrixA0T.postTranslate(i4 - i6, i3 - i5);
        }
        c51068OjV.A00.A08(matrixA0T);
    }

    public void A01(VideoPlayerParams videoPlayerParams) {
        VideoDataSource videoDataSource = videoPlayerParams.A0a;
        if (videoDataSource != null) {
            videoDataSource.A07.getClass();
            if (videoDataSource.A09 == EnumC90224Ix.A02) {
                C1CI c1ci = this.A01;
                if (c1ci.A0A()) {
                    A00(null, videoPlayerParams, this);
                } else {
                    c1ci.A06(new RunnableC54928RTh(null, videoPlayerParams, this));
                }
            }
        }
    }
}
