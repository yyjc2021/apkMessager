package p000X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.composer.audio.event.RequestCancelRecording;
import com.facebook.xapp.messaging.composer.audio.event.RequestLockEvent;
import com.facebook.xapp.messaging.composer.audio.event.RequestSendRecording;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;

/* renamed from: X.7us, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168807us {
    public final C168817ut A00;
    public final C137236bs A01;
    public final FbUserSession A02;

    public C168807us(FbUserSession fbUserSession, C137236bs c137236bs) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c137236bs, 2);
        this.A02 = fbUserSession;
        this.A01 = c137236bs;
        this.A00 = new C168817ut(fbUserSession);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0152, code lost:
    
        if (r18.getRawX() < (r19.getRootView().getWidth() / 4)) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0156, code lost:
    
        return p000X.EnumC168787uq.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x016a, code lost:
    
        if (r18.getRawX() >= (r19.getRootView().getWidth() / 4)) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x016e, code lost:
    
        return p000X.EnumC168787uq.A04;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC168787uq A00(MotionEvent motionEvent, View view, EnumC168787uq enumC168787uq) {
        C137236bs c137236bs;
        ComposerEvent composerEvent;
        LithoView lithoViewA00;
        Integer num;
        Float fValueOf;
        C24750yX.A0G(enumC168787uq, 2);
        int action = motionEvent.getAction();
        if (action == 1) {
            int iOrdinal = enumC168787uq.ordinal();
            if (iOrdinal == 0) {
                c137236bs = this.A01;
                composerEvent = RequestSendRecording.A03;
            } else if (iOrdinal == 2) {
                c137236bs = this.A01;
                composerEvent = RequestCancelRecording.A03;
            } else {
                if (iOrdinal != 1) {
                    throw C18N.A16();
                }
                c137236bs = this.A01;
                composerEvent = RequestLockEvent.A03;
            }
            AbstractC167517se.A02(c137236bs, composerEvent);
        } else {
            if (action == 2) {
                C168817ut c168817ut = this.A00;
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                boolean z = false;
                if (rawX < view.getRootView().getWidth() / 4) {
                    lithoViewA00 = C168817ut.A00(c168817ut);
                    if (lithoViewA00 != null) {
                        num = C0RG.A0C;
                        C168817ut.A01(lithoViewA00, c168817ut, num);
                    }
                } else if (c168817ut.A06 == null) {
                    if (c168817ut.A05 == null) {
                        View rootView = view.getRootView();
                        C24750yX.A0K(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                        FrameLayout frameLayout = (FrameLayout) rootView.findViewById(R.id._name_removed__res_0x7f0b0f02);
                        c168817ut.A05 = frameLayout;
                        if (frameLayout != null) {
                            Context context = frameLayout.getContext();
                            c168817ut.A04 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
                            c168817ut.A03 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000f);
                            c168817ut.A00 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190092);
                        }
                    }
                    FrameLayout frameLayout2 = c168817ut.A05;
                    if (frameLayout2 != null) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        frameLayout2.getLocationInWindow(iArr);
                        view.getLocationInWindow(iArr2);
                        int i = iArr2[1] - iArr[1];
                        if (Integer.valueOf(i) != null) {
                            int i2 = (i - c168817ut.A00) - c168817ut.A04;
                            if (Integer.valueOf(i2) != null) {
                                c168817ut.A02 = i2;
                                lithoViewA00 = C168817ut.A00(c168817ut);
                                if (lithoViewA00 != null) {
                                    lithoViewA00.setX(rawX - (c168817ut.A04 / 2));
                                    lithoViewA00.setY(c168817ut.A02);
                                    num = C0RG.A00;
                                    C168817ut.A01(lithoViewA00, c168817ut, num);
                                }
                            }
                        }
                    }
                } else {
                    lithoViewA00 = C168817ut.A00(c168817ut);
                    if (lithoViewA00 != null) {
                        lithoViewA00.setX(rawX - (c168817ut.A04 / 2.0f));
                        int i3 = (int) rawY;
                        LithoView lithoViewA002 = C168817ut.A00(c168817ut);
                        if (lithoViewA002 != null) {
                            int i4 = c168817ut.A02;
                            int i5 = c168817ut.A01;
                            int i6 = i4 + i5;
                            int i7 = c168817ut.A04;
                            int i8 = c168817ut.A03;
                            if (i3 <= i6 + i7 + i8) {
                                float f = 1.0f - ((i3 - r12) / ((i8 * 2) + i7));
                                int i9 = (i6 - i8) - i5;
                                int i10 = (i6 - ((int) (i8 * f))) - i5;
                                if (i9 < i10) {
                                    i9 = i10;
                                }
                                float f2 = i9;
                                LithoView lithoView = c168817ut.A06;
                                if (lithoView == null || (fValueOf = Float.valueOf(lithoView.getY())) == null || f2 != fValueOf.floatValue()) {
                                    lithoViewA002.setY(f2);
                                }
                                if (i3 <= i6 + c168817ut.A04) {
                                    z = true;
                                }
                            }
                        }
                        num = z ? C0RG.A01 : C0RG.A00;
                        C168817ut.A01(lithoViewA00, c168817ut, num);
                    }
                }
                int iOrdinal2 = enumC168787uq.ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 2) {
                        if (!z) {
                        }
                        return EnumC168787uq.A03;
                    }
                    if (iOrdinal2 != 1) {
                        throw C18N.A16();
                    }
                }
                if (!z) {
                }
                return EnumC168787uq.A03;
            }
            if (action != 3) {
                return null;
            }
        }
        C168817ut c168817ut2 = this.A00;
        LithoView lithoViewA003 = C168817ut.A00(c168817ut2);
        if (lithoViewA003 != null) {
            C168817ut.A01(lithoViewA003, c168817ut2, C0RG.A0C);
        }
        c168817ut2.A06 = null;
        c168817ut2.A05 = null;
        return EnumC168787uq.A04;
    }
}
