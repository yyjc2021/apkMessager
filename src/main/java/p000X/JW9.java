package p000X;

import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.composer.capturebutton.CaptureButton;

/* loaded from: classes8.dex */
public final /* synthetic */ class JW9 {
    public final /* synthetic */ ViewGroup A00;
    public final /* synthetic */ IZ5 A01;

    public /* synthetic */ JW9(ViewGroup viewGroup, IZ5 iz5) {
        this.A01 = iz5;
        this.A00 = viewGroup;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(EnumC131556Ha enumC131556Ha) {
        CaptureButton captureButton;
        C6HZ c6hz;
        IZN izn;
        CaptureButton captureButton2;
        IZ5 iz5 = this.A01;
        ViewGroup viewGroup = this.A00;
        KDA kda = iz5.A04.A00.A0A.A1L;
        C24750yX.A0G(enumC131556Ha, 0);
        C42578KCy c42578KCy = kda.A06;
        if (c42578KCy.A05 == EnumC131556Ha.A06) {
            IZN izn2 = c42578KCy.A01.A00.A18.A03;
            if (izn2 != null && (captureButton2 = izn2.A0B) != null) {
                captureButton2.A0E = false;
                captureButton2.invalidate();
            }
            c42578KCy.A04.AE4();
            CircularArtPickerView circularArtPickerView = c42578KCy.A00.A0V;
            if (circularArtPickerView != null) {
                View view = circularArtPickerView.A02;
                if (view != null) {
                    view.setSelected(false);
                }
                circularArtPickerView.A02 = null;
            }
        }
        c42578KCy.A05 = enumC131556Ha;
        switch (enumC131556Ha.ordinal()) {
            case 2:
            case 3:
            case 4:
                C42578KCy.A00(c42578KCy, C6HZ.A02);
                c42578KCy.A01.A00();
                C42041JuR c42041JuR = c42578KCy.A00;
                if (C42041JuR.A0N(c42041JuR)) {
                    C42041JuR.A0D(c42041JuR);
                }
                JVS jvs = c42578KCy.A01;
                EnumC131556Ha enumC131556Ha2 = c42578KCy.A05;
                izn = jvs.A00.A18.A03;
                if (izn != null) {
                    if (enumC131556Ha2 != EnumC131556Ha.A09) {
                        boolean z = enumC131556Ha2 == EnumC131556Ha.A02;
                        IZN.A00(((AbstractC41979JtA) izn).A04, izn.A01, izn);
                        CaptureButton captureButton3 = izn.A0B;
                        if (captureButton3 != null) {
                            captureButton3.A0A = z;
                            if (z) {
                                float[] fArr = {0.0f, 0.51f, 1.0f};
                                TypedArray typedArrayObtainStyledAttributes = AbstractC93734aB.A0B(captureButton3).getTheme().obtainStyledAttributes(null, AbstractC43441vY.A28, 0, captureButton3.A03);
                                C24750yX.A0C(typedArrayObtainStyledAttributes);
                                try {
                                    int[] iArr = {typedArrayObtainStyledAttributes.getColor(0, -16777216), typedArrayObtainStyledAttributes.getColor(1, -16777216), typedArrayObtainStyledAttributes.getColor(2, -16777216)};
                                    typedArrayObtainStyledAttributes.recycle();
                                    LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, AbstractC36435HSq.A04(captureButton3), AbstractC36435HSq.A05(captureButton3), iArr, fArr, Shader.TileMode.CLAMP);
                                    captureButton3.A05 = linearGradient;
                                    captureButton3.A0M.setShader(linearGradient);
                                } catch (Throwable th) {
                                    typedArrayObtainStyledAttributes.recycle();
                                    throw th;
                                }
                            } else {
                                Paint paint = captureButton3.A0M;
                                paint.setShader(null);
                                paint.setColor(captureButton3.A02);
                            }
                        }
                    }
                    AbstractC49542Gf.A07(iz5.A00, viewGroup.getResources().getString(enumC131556Ha.displayTextId));
                    return;
                }
                c42578KCy.A03.A00.A0T();
                AbstractC49542Gf.A07(iz5.A00, viewGroup.getResources().getString(enumC131556Ha.displayTextId));
                return;
            case 5:
                c6hz = C6HZ.A06;
                C42578KCy.A00(c42578KCy, c6hz);
                JVS jvs2 = c42578KCy.A01;
                EnumC131556Ha enumC131556Ha22 = c42578KCy.A05;
                izn = jvs2.A00.A18.A03;
                if (izn != null) {
                }
                c42578KCy.A03.A00.A0T();
                AbstractC49542Gf.A07(iz5.A00, viewGroup.getResources().getString(enumC131556Ha.displayTextId));
                return;
            case 6:
                c6hz = C6HZ.A04;
                C42578KCy.A00(c42578KCy, c6hz);
                JVS jvs22 = c42578KCy.A01;
                EnumC131556Ha enumC131556Ha222 = c42578KCy.A05;
                izn = jvs22.A00.A18.A03;
                if (izn != null) {
                }
                c42578KCy.A03.A00.A0T();
                AbstractC49542Gf.A07(iz5.A00, viewGroup.getResources().getString(enumC131556Ha.displayTextId));
                return;
            case 7:
                C42578KCy.A00(c42578KCy, C6HZ.A02);
                if (c42578KCy.A02.A00.A1f) {
                    JVS jvs3 = c42578KCy.A01;
                    jvs3.A00();
                    C42349K4c c42349K4c = jvs3.A00;
                    c42349K4c.A1O.A00(true);
                    c42578KCy.A04.BeQ();
                    c42578KCy.A00.A0Z();
                    IZN izn3 = c42349K4c.A18.A03;
                    if (izn3 != null && (captureButton = izn3.A0B) != null) {
                        captureButton.A0E = true;
                        captureButton.invalidate();
                    }
                    JVS jvs222 = c42578KCy.A01;
                    EnumC131556Ha enumC131556Ha2222 = c42578KCy.A05;
                    izn = jvs222.A00.A18.A03;
                    if (izn != null) {
                    }
                    c42578KCy.A03.A00.A0T();
                }
                break;
            default:
                AbstractC49542Gf.A07(iz5.A00, viewGroup.getResources().getString(enumC131556Ha.displayTextId));
                return;
        }
    }
}
