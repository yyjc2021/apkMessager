package p000X;

import android.content.Intent;
import com.facebook.messaging.business.bmcconversionfoundations.pdp.params.PdpInitParams;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.mdotme.model.PlatformRefParams;
import com.facebook.messaging.communitymessaging.adminonboarding.hintcard.HintCardParams;
import com.facebook.messaging.composer.params.ComposerInitParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadAssociatedFbGroup;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;

/* loaded from: classes7.dex */
public final class ECm {
    public Intent A00;
    public PdpInitParams A01;
    public CallToActionContextParams A02;
    public CallToAction A03;
    public PlatformRefParams A04;
    public HintCardParams A05;
    public ComposerInitParams A06;
    public ThreadKey A07;
    public GroupThreadAssociatedFbGroup A08;
    public C4IE A09;
    public EnumC83273tb A0A;
    public Integer A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    public final ThreadViewMessagesInitParams A00() {
        if (this.A0B != null) {
            if (this.A06 != null) {
                throw AnonymousClass001.A0P("Check failed.");
            }
            if (this.A0G != null) {
                throw AnonymousClass001.A0P("Check failed.");
            }
            if (this.A00 != null) {
                throw AnonymousClass001.A0P("Check failed.");
            }
            if (this.A09 != null) {
                throw AnonymousClass001.A0P("Check failed.");
            }
            if (this.A04 != null) {
                throw AnonymousClass001.A0P("Check failed.");
            }
            if (this.A03 != null) {
                throw AnonymousClass001.A0P("Check failed.");
            }
            if (this.A02 != null) {
                throw AnonymousClass001.A0P("Check failed.");
            }
            if (this.A0E != null) {
                throw AnonymousClass001.A0P("Check failed.");
            }
            if (this.A0F != null) {
                throw AnonymousClass001.A0P("Check failed.");
            }
            if (this.A07 != null) {
                throw AnonymousClass001.A0P("Check failed.");
            }
        }
        return new ThreadViewMessagesInitParams(this);
    }

    public final void A01(Integer num) {
        this.A0B = num;
    }
}
