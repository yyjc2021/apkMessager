package p000X;

import android.os.Build;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.OneLineComposerView;

/* renamed from: X.6b3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C136756b3 {
    public final /* synthetic */ C136646ar A00;

    public C136756b3(C136646ar c136646ar) {
        this.A00 = c136646ar;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A00(View view, MotionEvent motionEvent) {
        LithoView lithoView;
        A18 a18;
        C137306c4 c137306c4;
        C137916d8 c137916d8A00;
        if (Build.VERSION.SDK_INT >= 34) {
            C136646ar c136646ar = this.A00;
            if (AbstractC93744aC.A1S(c136646ar)) {
                ((C24K) c136646ar.A11.get()).A03();
            }
        }
        OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A00.A0B;
        if (motionEvent.getAction() == 1 && ((c137306c4 = oneLineComposerView.A0c) == null || (c137916d8A00 = C137316c5.A00(c137306c4.A04)) == null || !c137916d8A00.A0J)) {
            oneLineComposerView.A0z = false;
        }
        C137306c4 c137306c42 = oneLineComposerView.A0c;
        if (c137306c42 != null) {
            if (c137306c42.A05.A05(view, motionEvent) || c137306c42.A03.A05(view, motionEvent)) {
                return true;
            }
            C137916d8 c137916d8A002 = C137316c5.A00(c137306c42.A04);
            if (c137916d8A002 != null) {
                c137916d8A002.A02 = view;
                c137916d8A002.A00 = (int) motionEvent.getRawX();
                if (c137916d8A002.A0J && !c137916d8A002.A0I) {
                    A5f a5f = c137916d8A002.A04;
                    if (a5f != null && (a18 = a5f.A01) != null) {
                        C9YV c9yv = a18.A04;
                        C9YV c9yv2 = C9YV.A06;
                        if (c9yv == c9yv2) {
                            int rawX = (int) motionEvent.getRawX();
                            int width = view.getRootView().getWidth();
                            if (rawX < width / 4) {
                                boolean z = rawX > width / 8;
                                int action = motionEvent.getAction();
                                if (action == 0) {
                                    if (a18.A05 != z) {
                                        A18.A01(a18, z);
                                        return false;
                                    }
                                } else if (action != 1) {
                                    if (action == 2) {
                                    }
                                } else if (a18.A05) {
                                    A18.A01(a18, false);
                                    a18.A02.A00(c9yv2);
                                    return false;
                                }
                            }
                        }
                    }
                    C209499xf c209499xf = c137916d8A002.A06;
                    if (c209499xf != null && (lithoView = c209499xf.A07) != null) {
                        int action2 = motionEvent.getAction();
                        if (action2 != 1) {
                            if (action2 == 2) {
                                lithoView.setX(motionEvent.getRawX() - (c209499xf.A02 / 2.0f));
                                FbUserSession fbUserSession = c209499xf.A04;
                                if (c209499xf.A07 != null) {
                                    int rawY = (int) motionEvent.getRawY();
                                    LithoView lithoView2 = c209499xf.A07;
                                    boolean z2 = false;
                                    if ((lithoView2 != null ? lithoView2.getParent() : null) != null && rawY <= c209499xf.A00 + c209499xf.A03 + c209499xf.A02) {
                                        z2 = true;
                                    }
                                    if (c209499xf.A0B != z2) {
                                        c209499xf.A0B = z2;
                                        C7Y3 c7y3 = c209499xf.A08;
                                        C137916d8 c137916d8 = c7y3.A01;
                                        c137916d8.A0C = z2 ? C0RG.A01 : C0RG.A00;
                                        FbUserSession fbUserSession2 = c7y3.A00;
                                        C137916d8.A03(fbUserSession2, c137916d8);
                                        C137916d8.A04(fbUserSession2, c137916d8);
                                        if (c209499xf.A0A != C0RG.A0C) {
                                            LithoView lithoView3 = c209499xf.A07;
                                            C24750yX.A0F(lithoView3);
                                            C209499xf.A00(fbUserSession, lithoView3, c209499xf, z2 ? C0RG.A01 : C0RG.A00);
                                            AbstractC185038n3.A00((Vibrator) C273418w.A0D(((C199439bb) C273418w.A0D(c209499xf.A05)).A00), 180, 50L);
                                        }
                                    }
                                }
                                int rawY2 = (int) motionEvent.getRawY();
                                LithoView lithoView4 = c209499xf.A07;
                                if (lithoView4 != null) {
                                    int i = c209499xf.A00;
                                    int i2 = c209499xf.A03;
                                    int i3 = i + i2;
                                    int i4 = c209499xf.A02;
                                    int i5 = c209499xf.A01;
                                    if (rawY2 <= i3 + i4 + i5) {
                                        int iMax = Math.max((i3 - i5) - i2, (i3 - ((int) (i5 * (1.0f - ((rawY2 - r3) / ((i5 * 2) + i4)))))) - i2);
                                        if (iMax != lithoView4.getY()) {
                                            lithoView4.setY(iMax);
                                        }
                                    }
                                }
                            }
                        } else if (c209499xf.A0B) {
                            c209499xf.A0B = false;
                            C7Y3 c7y32 = c209499xf.A08;
                            C137916d8 c137916d82 = c7y32.A01;
                            C133736Py c133736Py = (C133736Py) c137916d82.A0N.get();
                            FbUserSession fbUserSession3 = c7y32.A00;
                            c133736Py.A08(C0RG.A0N, c137916d82.A0E);
                            C137916d8.A02(fbUserSession3, c137916d82);
                            return false;
                        }
                        if (motionEvent.getAction() == 1) {
                        }
                    } else if (motionEvent.getAction() == 1) {
                        c137916d8A002.A08(C18O.A1W(c137916d8A002.A0D, C0RG.A01));
                        return false;
                    }
                }
            }
        }
        return false;
    }
}
