package p000X;

import android.graphics.Rect;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.C0424R;
import java.util.List;

/* renamed from: X.P3f */
/* loaded from: classes10.dex */
public final class C51800P3f extends AbstractC53883Qhv implements Cloneable {
    public Rect A00;
    public Rect A01;
    public C51797P3c A02;
    public C53992Qki A03;
    public C53992Qki A04;
    public C53992Qki A05;
    public C53992Qki A06;
    public Boolean A07;
    public Boolean A08;
    public Boolean A09;
    public Boolean A0A;
    public Boolean A0B;
    public Boolean A0C;
    public Double A0D;
    public Double A0E;
    public Double A0F;
    public Float A0G;
    public Float A0H;
    public Integer A0I;
    public Integer A0J;
    public Integer A0K;
    public Integer A0L;
    public Integer A0M;
    public Integer A0N;
    public Integer A0O;
    public Integer A0P;
    public Integer A0Q;
    public Integer A0R;
    public Integer A0S;
    public Integer A0T;
    public Integer A0U;
    public Integer A0V;
    public Integer A0W;
    public Integer A0X;
    public Long A0Y;
    public String A0Z;
    public String A0a;
    public List A0b;
    public List A0c;
    public int[] A0d;

    public String A06() {
        StringBuilder sbA0l = AnonymousClass001.A0l(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        sbA0l.append("mFocusMode");
        sbA0l.append('=');
        sbA0l.append(this.A0M);
        sbA0l.append(",mAntibanding");
        sbA0l.append('=');
        sbA0l.append(this.A0I);
        sbA0l.append(",mColorEffect");
        sbA0l.append('=');
        sbA0l.append(this.A0J);
        sbA0l.append(",mIsAutoExposureLock");
        sbA0l.append('=');
        sbA0l.append(this.A08);
        sbA0l.append(",mIsAutoWhiteBalanceLock");
        sbA0l.append('=');
        sbA0l.append(this.A09);
        sbA0l.append(",mFlashMode");
        sbA0l.append('=');
        sbA0l.append(this.A0L);
        sbA0l.append(",mExposureCompensation");
        sbA0l.append('=');
        sbA0l.append(this.A0K);
        sbA0l.append(",mFocusAreas");
        sbA0l.append('=');
        sbA0l.append(AbstractC53883Qhv.A04(this.A0b));
        sbA0l.append(",mHorizontalViewAngle");
        sbA0l.append('=');
        sbA0l.append(this.A0G);
        sbA0l.append(",mVerticalViewAngle");
        sbA0l.append('=');
        sbA0l.append(this.A0H);
        sbA0l.append(",mJpegQuality");
        sbA0l.append('=');
        sbA0l.append(this.A0O);
        sbA0l.append(",mJpegThumbnailQuality");
        sbA0l.append('=');
        sbA0l.append(this.A0P);
        sbA0l.append(",mJpegThumbnailSize");
        sbA0l.append('=');
        C53992Qki c53992Qki = this.A03;
        String strFlattenToString = StrictModeDI.empty;
        if (c53992Qki != null) {
            C53992Qki.A01(c53992Qki, sbA0l);
        } else {
            sbA0l.append(StrictModeDI.empty);
        }
        sbA0l.append(",mMeteringAreas");
        sbA0l.append('=');
        sbA0l.append(AbstractC53883Qhv.A04(this.A0c));
        sbA0l.append(",mPictureFormat");
        sbA0l.append('=');
        sbA0l.append(this.A0R);
        sbA0l.append(",mPictureSize");
        sbA0l.append('=');
        C53992Qki c53992Qki2 = this.A04;
        if (c53992Qki2 != null) {
            C53992Qki.A01(c53992Qki2, sbA0l);
        } else {
            sbA0l.append(StrictModeDI.empty);
        }
        sbA0l.append(",mYuvPictureSize");
        sbA0l.append('=');
        sbA0l.append(StrictModeDI.empty);
        sbA0l.append(",mPreviewFormat");
        sbA0l.append('=');
        sbA0l.append(this.A0S);
        sbA0l.append(",mPreviewFpsRange");
        sbA0l.append('=');
        int[] iArr = this.A0d;
        sbA0l.append(iArr[0]);
        sbA0l.append('-');
        sbA0l.append(iArr[1]);
        sbA0l.append(",mPreviewSize");
        sbA0l.append('=');
        C53992Qki c53992Qki3 = this.A05;
        if (c53992Qki3 != null) {
            C53992Qki.A01(c53992Qki3, sbA0l);
        } else {
            sbA0l.append(StrictModeDI.empty);
        }
        sbA0l.append(",mIsoSensitivity");
        sbA0l.append('=');
        sbA0l.append(this.A0N);
        sbA0l.append(",mSceneMode");
        sbA0l.append('=');
        sbA0l.append(this.A0U);
        sbA0l.append(",mIsVideoStabilizationEnabled");
        sbA0l.append('=');
        sbA0l.append(this.A0B);
        sbA0l.append(",mIsPreviewStabilizationEnabled");
        sbA0l.append('=');
        sbA0l.append(false);
        sbA0l.append(",mVideoSize");
        sbA0l.append('=');
        C53992Qki c53992Qki4 = this.A06;
        if (c53992Qki4 != null) {
            C53992Qki.A01(c53992Qki4, sbA0l);
        } else {
            sbA0l.append(StrictModeDI.empty);
        }
        sbA0l.append(",mWhiteBalance");
        sbA0l.append('=');
        sbA0l.append(this.A0W);
        sbA0l.append(",mZoom");
        sbA0l.append('=');
        sbA0l.append(this.A0X);
        sbA0l.append(",mPreviewRect");
        sbA0l.append("=(");
        Rect rect = this.A01;
        sbA0l.append(rect != null ? rect.flattenToString() : StrictModeDI.empty);
        sbA0l.append(')');
        sbA0l.append(",mPictureRect");
        sbA0l.append("=(");
        Rect rect2 = this.A00;
        if (rect2 != null) {
            strFlattenToString = rect2.flattenToString();
        }
        sbA0l.append(strFlattenToString);
        sbA0l.append(')');
        sbA0l.append(",mRecordingHint");
        sbA0l.append('=');
        sbA0l.append(this.A0C);
        sbA0l.append(",mGpsAltitude");
        sbA0l.append('=');
        sbA0l.append(this.A0D);
        sbA0l.append(",mGpsLongitude");
        sbA0l.append('=');
        sbA0l.append(this.A0F);
        sbA0l.append(",mGpsLatitude");
        sbA0l.append('=');
        sbA0l.append(this.A0E);
        sbA0l.append(",mGpsProcessingMethod");
        sbA0l.append('=');
        sbA0l.append(this.A0Z);
        sbA0l.append(",mGpsTimestamp");
        sbA0l.append('=');
        sbA0l.append(this.A0Y);
        sbA0l.append(",mPhotoRotation");
        sbA0l.append('=');
        sbA0l.append(this.A0Q);
        sbA0l.append(",mVideoRotation");
        sbA0l.append('=');
        sbA0l.append(this.A0V);
        sbA0l.append(",mIsoSensitivity");
        sbA0l.append('=');
        sbA0l.append(this.A0N);
        sbA0l.append(",mSourceConfig");
        sbA0l.append('=');
        sbA0l.append(this.A0a);
        sbA0l.append(",mFlashStrength");
        sbA0l.append('=');
        return AnonymousClass001.A0b(null, sbA0l);
    }

    public void A07(C53393QFe c53393QFe, Object obj) {
        int i = c53393QFe.A00;
        if (i == 0) {
            this.A08 = (Boolean) obj;
            return;
        }
        if (i == 1) {
            this.A09 = (Boolean) obj;
            return;
        }
        if (i == 2) {
            if (AbstractC50864Ofz.A1a(QYE.A0Q, this.A02)) {
                C06D.A02(obj);
                boolean zA1U = AnonymousClass001.A1U(obj);
                A07(AbstractC53883Qhv.A0t, Integer.valueOf(zA1U ? 17 : 0));
                if (zA1U) {
                    A07(AbstractC53883Qhv.A0s, false);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            this.A0B = (Boolean) obj;
            return;
        }
        if (i == 27) {
            this.A0Y = (Long) obj;
            return;
        }
        if (i == 42) {
            this.A0Z = (String) obj;
            return;
        }
        if (i == 45) {
            this.A07 = (Boolean) obj;
            return;
        }
        if (i != 52) {
            if (i == 57) {
                this.A0A = (Boolean) obj;
                return;
            }
            if (i == 59) {
                this.A0V = (Integer) obj;
                return;
            }
            switch (i) {
                case 8:
                    this.A0C = (Boolean) obj;
                    return;
                case 9:
                    this.A0M = (Integer) obj;
                    return;
                case 10:
                    this.A0L = (Integer) obj;
                    return;
                case 11:
                    this.A0I = (Integer) obj;
                    return;
                case 12:
                    this.A0J = (Integer) obj;
                    return;
                case 13:
                    this.A0K = (Integer) obj;
                    return;
                case 14:
                    this.A0O = (Integer) obj;
                    return;
                case 15:
                    this.A0P = (Integer) obj;
                    return;
                default:
                    switch (i) {
                        case 17:
                            this.A0R = (Integer) obj;
                            return;
                        case 18:
                            this.A0S = (Integer) obj;
                            return;
                        case 19:
                            this.A0T = (Integer) obj;
                            return;
                        default:
                            switch (i) {
                                case 21:
                                    this.A0Q = (Integer) obj;
                                    return;
                                case 22:
                                    this.A0N = (Integer) obj;
                                    return;
                                case 23:
                                    this.A0U = (Integer) obj;
                                    return;
                                case 24:
                                    this.A0W = (Integer) obj;
                                    return;
                                case 25:
                                    this.A0X = (Integer) obj;
                                    return;
                                default:
                                    switch (i) {
                                        case 30:
                                            this.A0D = (Double) obj;
                                            return;
                                        case 31:
                                            this.A0F = (Double) obj;
                                            return;
                                        case 32:
                                            this.A0E = (Double) obj;
                                            return;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                            C53992Qki c53992Qki = (C53992Qki) obj;
                                            this.A05 = c53992Qki;
                                            this.A01 = c53992Qki != null ? new Rect(0, 0, c53992Qki.A02, c53992Qki.A01) : null;
                                            return;
                                        case 34:
                                            C53992Qki c53992Qki2 = (C53992Qki) obj;
                                            this.A04 = c53992Qki2;
                                            this.A00 = c53992Qki2 != null ? new Rect(0, 0, c53992Qki2.A02, c53992Qki2.A01) : null;
                                            return;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                            this.A06 = (C53992Qki) obj;
                                            return;
                                        case 36:
                                            this.A03 = (C53992Qki) obj;
                                            return;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                            this.A0b = QUV.A00((List) obj);
                                            return;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                            this.A0c = QUV.A00((List) obj);
                                            return;
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                            int[] iArr = (int[]) obj;
                                            if (iArr == null || iArr.length != 2) {
                                                return;
                                            }
                                            int[] iArr2 = this.A0d;
                                            iArr2[0] = iArr[0];
                                            iArr2[1] = iArr[1];
                                            return;
                                        default:
                                            throw AbstractC50864Ofz.A11("Cannot directly set: ", i);
                                    }
                            }
                    }
            }
        }
    }

    public Object clone() {
        return super.clone();
    }
}
