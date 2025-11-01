package p000X;

import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removememberfromchatmenuitem.RemoveMemberFromChatMenuItemImplementation;
import java.util.ListIterator;

/* renamed from: X.DQz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28227DQz implements HPV {
    public final /* synthetic */ RemoveMemberFromChatMenuItemImplementation A00;

    public C28227DQz(RemoveMemberFromChatMenuItemImplementation removeMemberFromChatMenuItemImplementation) {
        this.A00 = removeMemberFromChatMenuItemImplementation;
    }

    @Override // p000X.HPV
    public void CTa(ServiceException serviceException) throws Resources.NotFoundException {
        RemoveMemberFromChatMenuItemImplementation removeMemberFromChatMenuItemImplementation = this.A00;
        String localizedMessage = serviceException.getLocalizedMessage();
        C41681s6 c41681s6 = removeMemberFromChatMenuItemImplementation.A05;
        C125865w9 c125865w9 = (C125865w9) AbstractC22356AkH.A0m(c41681s6, 49309);
        Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s6);
        String string = resourcesA0E.getString(2132023193);
        if (localizedMessage == null) {
            localizedMessage = AbstractC93744aC.A0k(resourcesA0E, 2132023187);
        }
        c125865w9.A02(new GRP(null, DCT.A00, null, localizedMessage, string, -1));
    }

    @Override // p000X.HPV
    public void CYT() {
        Object objPrevious;
        RemoveMemberFromChatMenuItemImplementation removeMemberFromChatMenuItemImplementation = this.A00;
        removeMemberFromChatMenuItemImplementation.A07.C13("remove_from_chat_success");
        ListIterator listIteratorA14 = AbstractC22362AkN.A14(removeMemberFromChatMenuItemImplementation.A03);
        while (true) {
            if (!listIteratorA14.hasPrevious()) {
                objPrevious = null;
                break;
            } else {
                objPrevious = listIteratorA14.previous();
                if (((Fragment) objPrevious).getActivity() != null) {
                    break;
                }
            }
        }
        Fragment fragment = (Fragment) objPrevious;
        if (fragment != null) {
            AbstractC22359AkK.A0X().A02(fragment.requireActivity(), removeMemberFromChatMenuItemImplementation.A08, AbstractC165627oS.A14(removeMemberFromChatMenuItemImplementation.A02, removeMemberFromChatMenuItemImplementation.A09.A0a.firstName, 2132031561), false);
        }
    }
}
