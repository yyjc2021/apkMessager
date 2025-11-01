package p000X;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.google.common.collect.ImmutableList;
import kotlin.Deprecated;

/* renamed from: X.7nE */
/* loaded from: classes4.dex */
public interface InterfaceC165037nE {
    void AEc(ThreadKey threadKey, EnumC28021Bz enumC28021Bz);

    void AGh();

    Activity AXY();

    @Deprecated(message = "")
    C40191pC AbA();

    Fragment Api();

    ViewGroup AzW();

    InterfaceC165107nL BBW();

    EnumC28021Bz BJI();

    C142326lE BOM(Message message);

    boolean BVH();

    boolean Bbz();

    void Bdg();

    void Bja();

    void Bjb(MessageDeepLinkInfo messageDeepLinkInfo);

    void CF6();

    void CFl(ThreadKey threadKey);

    void CZq();

    void CfQ(MontageComposerFragmentParams montageComposerFragmentParams);

    void Cfe(ExtensionParams extensionParams);

    void CgB(int i);

    void Cgh();

    void Clu(String str);

    void Crd(boolean z);

    void CvC(C5QV c5qv, Message message);

    void DAL(C6CV c6cv);

    void DAM(String str, String str2);

    void DGW(Message message);

    void DHf();

    void DHp(int i);

    void DIO();

    void DIP(ImmutableList immutableList, Runnable runnable);
}
