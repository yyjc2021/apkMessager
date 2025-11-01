package p000X;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.google.common.collect.ImmutableList;

/* renamed from: X.7nG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC165057nG {
    void Bns();

    void Bny(int i, Intent intent);

    void Boi(boolean z);

    void BrO(ThreadKey threadKey, ThreadKey threadKey2);

    void BuZ();

    void C0C();

    void C8C(ThreadViewMessagesInitParams threadViewMessagesInitParams);

    void CB0(int i);

    void CB1();

    void CB7();

    void CF4(ImmutableList immutableList, ImmutableList immutableList2);

    void CF5();

    void CF7();

    void CHG(C60U c60u, ThreadViewParams threadViewParams);

    void CHH(C60U c60u, ThreadViewParams threadViewParams);

    void CNh(ThreadKey threadKey);

    void CQC(Bundle bundle);

    void CTS(C5QV c5qv, Message message);

    void CZb(ThreadKey threadKey);

    void CZi(ThreadKey threadKey);

    void CZj(ThreadKey threadKey);

    void CZk(String str);

    void CZm(ThreadKey threadKey);

    void CZo(ThreadKey threadKey, ThreadViewParams threadViewParams);

    void CZt(ThreadKey threadKey);

    void CZu(ThreadKey threadKey);

    void CZv(ThreadKey threadKey);

    void Ca5(InterfaceC187048r6 interfaceC187048r6);

    void Ca8(ThreadKey threadKey);

    void CeC(View view);

    void onActivityResult(int i, int i2, Intent intent);

    void onAttachFragment(Fragment fragment);

    void onCreate(Bundle bundle);

    void onDestroy();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void onStart();

    void onStop();
}
