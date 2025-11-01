package com.facebook.video.plugins;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageButton;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.EventBuilder;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC131976Ja;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC18990nK;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36482HUz;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC56223RyW;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass899;
import p000X.C131276Fw;
import p000X.C167327sI;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C39140IhC;
import p000X.C6I3;
import p000X.C6IX;
import p000X.C7Lo;
import p000X.ECK;
import p000X.EnumC105054wK;
import p000X.K07;
import p000X.L6Q;

/* loaded from: classes8.dex */
public class VideoControlPlugin extends C7Lo {
    public C6IX A00;
    public final ImageButton A01;
    public final ImageButton A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final ViewGroup A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoControlPlugin(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A07 = C273518x.A00(114960);
        this.A06 = C273518x.A00(66885);
        this.A03 = C273318u.A00(66684);
        this.A04 = AbstractC93734aB.A0X();
        this.A05 = AbstractC165607oQ.A0L();
        A0D(C01932._name_removed__res_0x7f1e07e6);
        A0g(C39140IhC.A00(this, 64), C39140IhC.A00(this, 65));
        ImageButton imageButton = (ImageButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b182f);
        this.A02 = imageButton;
        ImageButton imageButton2 = (ImageButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b182e);
        this.A01 = imageButton2;
        this.A08 = AbstractC36436HSr.A0O(this, R.id._name_removed__res_0x7f0b05ae);
        K07.A01(imageButton, this, 63);
        K07.A01(imageButton2, this, 64);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(VideoControlPlugin videoControlPlugin, Integer num) {
        boolean z;
        String strName;
        C6IX c6ixA06;
        C167327sI c167327sIA06;
        if (AbstractC131976Ja.A00()) {
            String strA00 = AbstractC18990nK.A00(((AbstractC36482HUz) videoControlPlugin).A07);
            C24750yX.A0C(strA00);
            String str = ((AbstractC36482HUz) videoControlPlugin).A0A;
            PlayerOrigin playerOrigin = ((AbstractC36482HUz) videoControlPlugin).A03;
            if (str == null || playerOrigin == null || (c167327sIA06 = ((C131276Fw) C273418w.A0D(videoControlPlugin.A06)).A06(playerOrigin, str)) == null) {
                z = false;
            } else {
                z = true;
                if (c167327sIA06.A1Q()) {
                    strA00 = Integer.toHexString(c167327sIA06.hashCode());
                }
            }
            String strValueOf = StrictModeDI.empty;
            boolean zAreEqual = C24750yX.areEqual(strA00, StrictModeDI.empty);
            EventBuilder eventBuilderAnnotate = C273418w.A0C(videoControlPlugin.A05).markEventBuilder(1900578, "logPlayButtonClicked").annotate("state", AbstractC50862Ofx.A00(145)).annotate("play_button_state", num.intValue() != 0 ? "EMITTED" : "CLICKED").annotate("player_hashcode", strA00);
            C6I3 c6i3 = videoControlPlugin.A0M;
            EventBuilder eventBuilderAnnotate2 = eventBuilderAnnotate.annotate(AbstractC93724aA.A00(441), String.valueOf(c6i3 != null ? c6i3.name() : null)).annotate("player_origin", String.valueOf(playerOrigin));
            if (zAreEqual) {
                strName = StrictModeDI.empty;
            } else {
                L6Q l6q = ((AbstractC36482HUz) videoControlPlugin).A08;
                if (l6q != null) {
                    c6ixA06 = l6q.B6L();
                    if (c6ixA06 == null) {
                        c6ixA06 = C6IX.A0C;
                    }
                    strName = c6ixA06.name();
                } else {
                    AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) videoControlPlugin).A09;
                    PlayerOrigin playerOrigin2 = ((AbstractC36482HUz) videoControlPlugin).A03;
                    String str2 = ((AbstractC36482HUz) videoControlPlugin).A0A;
                    if (anonymousClass899 != null && str2 != null && playerOrigin2 != null) {
                        c6ixA06 = anonymousClass899.A06(playerOrigin2, str2);
                    }
                    strName = c6ixA06.name();
                }
            }
            EventBuilder eventBuilderAnnotate3 = eventBuilderAnnotate2.annotate(AbstractC56223RyW.A00(13), strName);
            if (!zAreEqual) {
                strValueOf = String.valueOf(z);
            }
            eventBuilderAnnotate3.annotate("is_groot", strValueOf).annotate(TraceFieldType.VideoId, String.valueOf(((AbstractC36482HUz) videoControlPlugin).A0A)).annotate("event_bus_hashcode", AbstractC18990nK.A00(((AbstractC36482HUz) videoControlPlugin).A06)).setLevel(7).report();
        }
    }

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return "VideoControlPlugin";
    }

    @Override // p000X.AbstractC36482HUz
    public void A0O() {
        A0j(null, C6IX.A0C);
        super.A0O();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0j(EnumC105054wK enumC105054wK, C6IX c6ix) {
        ImageButton imageButton;
        if (c6ix == null) {
            L6Q l6q = ((AbstractC36482HUz) this).A08;
            if (l6q != null) {
                c6ix = l6q.B6L();
                if (c6ix == null) {
                    c6ix = C6IX.A0C;
                }
            } else {
                AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) this).A09;
                PlayerOrigin playerOrigin = ((AbstractC36482HUz) this).A03;
                String str = ((AbstractC36482HUz) this).A0A;
                if (anonymousClass899 != null && str != null && playerOrigin != null) {
                    c6ix = anonymousClass899.A06(playerOrigin, str);
                }
            }
        }
        int iOrdinal = c6ix.ordinal();
        if (iOrdinal == 4 || iOrdinal == 3) {
            this.A01.setVisibility(0);
            this.A02.setVisibility(8);
        } else if (iOrdinal == 7 || iOrdinal == 6 || iOrdinal == 9) {
            this.A01.setVisibility(8);
            this.A02.setVisibility(0);
        }
        if (enumC105054wK != EnumC105054wK.A2M) {
            C6IX c6ix2 = this.A00;
            if (c6ix2 == C6IX.A02 && c6ix == C6IX.A06) {
                imageButton = this.A02;
            } else {
                C6IX c6ix3 = C6IX.A08;
                if (c6ix2 == c6ix3 || c6ix != c6ix3) {
                    return;
                } else {
                    imageButton = this.A01;
                }
            }
            C24750yX.A0G(imageButton, 0);
            imageButton.sendAccessibilityEvent(8);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoControlPlugin(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ VideoControlPlugin(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoControlPlugin(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
