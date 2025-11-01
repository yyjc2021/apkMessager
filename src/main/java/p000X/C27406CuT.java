package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.messaging.forward.MessageForwardUtil;
import com.facebook.messaging.media.viewer.gridview.MediaGridViewFragment;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.CuT */
/* loaded from: classes6.dex */
public final class C27406CuT {
    public final MediaGridViewFragment A00(Context context, FbUserSession fbUserSession, MediaViewerTheme mediaViewerTheme, ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX, Long l, ArrayList arrayList, List list, boolean z, boolean z2, boolean z3) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C18O.A1P(mediaViewerTheme, 3, arrayList);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("media_viewer_theme_key", new OpaqueParcelable(mediaViewerTheme));
        bundleA0G.putParcelableArrayList("media_message_items_key", AnonymousClass001.A0v(list));
        bundleA0G.putParcelable("thread_key_key", new OpaqueParcelable(threadKey));
        bundleA0G.putBoolean("has_consistent_thread_fbid", AnonymousClass001.A1S(l));
        if (l != null) {
            AbstractC22353AkE.A19(bundleA0G, l, "consistent_thread_fbid");
        }
        bundleA0G.putBoolean("should_hide_forward_button_key", z2);
        bundleA0G.putBoolean("should_hide_edit_button_key", z);
        bundleA0G.putBoolean("read_only_key", z3);
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((EnumC84593wU) it.next()).name());
        }
        bundleA0G.putStringArrayList("restricted_features_theme_key", AnonymousClass001.A0v(arrayListA1R));
        C273418w c273418wA0J = AbstractC165607oQ.A0J();
        if (interfaceC164647mX != null) {
            C22383Akj c22383AkjA0B = C22383Akj.A0B(bundleA0G, c273418wA0J, 37);
            AbstractC272018e.A05(69437);
            List list2 = C149906yU.A01;
            Message messageA4r = new C149906yU(AbstractC93734aB.A0y(new C149946yY(fbUserSession, context))).A4r(threadKey, interfaceC164647mX);
            if (messageA4r != null) {
                messageA4r = MessageForwardUtil.A00(messageA4r, interfaceC164647mX, ((FbUserSessionImpl) fbUserSession).A00);
            }
            c22383AkjA0B.invoke(messageA4r);
        }
        MediaGridViewFragment mediaGridViewFragment = new MediaGridViewFragment();
        mediaGridViewFragment.setArguments(bundleA0G);
        return mediaGridViewFragment;
    }
}
