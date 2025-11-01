package p000X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;

/* renamed from: X.Axf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23128Axf extends ViewModel {
    public MutableLiveData A00;
    public MutableLiveData A01;
    public MutableLiveData A02;
    public MutableLiveData A03;
    public MutableLiveData A04;
    public MutableLiveData A05;
    public C273418w A06;
    public Long A07;
    public Long A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public boolean A0D;

    public final CommunityChannelPrivacyType A00() {
        Object value = this.A00.getValue();
        if (value != null) {
            return (CommunityChannelPrivacyType) value;
        }
        throw AnonymousClass001.A0O();
    }

    public final MessengerApprovalMode A01() {
        if (A00() != CommunityChannelPrivacyType.PUBLIC) {
            return MessengerApprovalMode.A04;
        }
        Object value = this.A04.getValue();
        if (value != null) {
            return (MessengerApprovalMode) value;
        }
        throw AnonymousClass001.A0O();
    }
}
