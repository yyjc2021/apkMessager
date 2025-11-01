package p000X;

import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.messaging.sharedimage.sharedmediareactions.SharedMediaWithReactions;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C78 extends AbstractC26194CXw {
    public View A00;
    public C0X0 A01;
    public FbUserSession A02;
    public InterfaceC875145m A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public SharedAlbumArgs A07;
    public C26117CSo A08;
    public C27612Cya A09;
    public CVi A0A;
    public BQU A0B;
    public InterfaceC165107nL A0C;
    public Function0 A0D;
    public Function1 A0E;
    public boolean A0F;

    public static final int A00(C78 c78, String str) {
        List list;
        List list2;
        LiveData liveData = c78.A0A.A01;
        BQU bqu = (BQU) liveData.getValue();
        Object obj = null;
        if (bqu != null && (list2 = bqu.A07) != null) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (C24750yX.areEqual(((C23902BQf) next).A0D, str)) {
                    obj = next;
                    break;
                }
            }
        }
        BQU bqu2 = (BQU) liveData.getValue();
        if (bqu2 == null || (list = bqu2.A07) == null) {
            return 0;
        }
        return list.indexOf(obj);
    }

    public static final SharedMediaWithReactions A01(C23902BQf c23902BQf, C78 c78) {
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A0K = c78.A07.A01;
        c5vsA00.A0R = c23902BQf.A0J ? C5VO.A0I : C5VO.A0G;
        Uri uri = c23902BQf.A04;
        if (uri == null) {
            uri = Uri.EMPTY;
        }
        C24750yX.A0F(uri);
        c5vsA00.A03(uri);
        c5vsA00.A0U = new MediaUploadResult(c23902BQf.A0F);
        c5vsA00.A0F = c23902BQf.A05;
        c5vsA00.A06 = c23902BQf.A02;
        c5vsA00.A08 = c23902BQf.A03;
        c5vsA00.A00 = c23902BQf.A00;
        c5vsA00.A04 = c23902BQf.A01;
        MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
        String str = c23902BQf.A0B;
        String str2 = c23902BQf.A0E;
        String str3 = c23902BQf.A0D;
        A00(c78, str3);
        String str4 = c23902BQf.A0C;
        C24750yX.A0J(str, str2);
        C24750yX.A0G(str3, 6);
        SharedMediaWithReactions sharedMediaWithReactions = new SharedMediaWithReactions(mediaResourceA0p, str, str2, "");
        sharedMediaWithReactions.A00 = str3;
        sharedMediaWithReactions.A01 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sharedMediaWithReactions;
    }
}
