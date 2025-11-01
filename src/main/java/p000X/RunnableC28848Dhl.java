package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.messaging.communitymessaging.communitynickname.SetCommunityNicknameDialogFragment;

/* renamed from: X.Dhl */
/* loaded from: classes6.dex */
public final class RunnableC28848Dhl implements Runnable {
    public static final String __redex_internal_original_name = "SetCommunityNicknameDialogFragment$fetchNickname$1$onChanged$1";
    public final /* synthetic */ MutableLiveData A00;
    public final /* synthetic */ SetCommunityNicknameDialogFragment A01;
    public final /* synthetic */ DGK A02;
    public final /* synthetic */ String A03;

    public RunnableC28848Dhl(MutableLiveData mutableLiveData, SetCommunityNicknameDialogFragment setCommunityNicknameDialogFragment, DGK dgk, String str) {
        this.A01 = setCommunityNicknameDialogFragment;
        this.A03 = str;
        this.A00 = mutableLiveData;
        this.A02 = dgk;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SetCommunityNicknameDialogFragment setCommunityNicknameDialogFragment = this.A01;
        String str = this.A03;
        setCommunityNicknameDialogFragment.A04 = str;
        String str2 = setCommunityNicknameDialogFragment.A05;
        if (str2 == null || str2.length() == 0) {
            SetCommunityNicknameDialogFragment.A08(setCommunityNicknameDialogFragment, str);
        }
        ((C26187CWz) C273418w.A0D(setCommunityNicknameDialogFragment.A07)).A00(setCommunityNicknameDialogFragment.A04, setCommunityNicknameDialogFragment.A05, 1, 1);
        this.A00.removeObserver(this.A02);
    }
}
