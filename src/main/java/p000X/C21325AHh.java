package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.AHh, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21325AHh implements InterfaceC22127AgD {
    public Fragment A00;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        AbstractC93764aE.A0j(0, c41681s6, interfaceC21908AcS, c209489xe);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        if (!(interfaceC164647mX instanceof C5WZ)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1D(interfaceC164647mX, "Tried to save a photo message that wasn't a PhotoMessage: ", sbA0k);
            C18960nH.A0G("SaveAllImagesActionDrawerListener", sbA0k.toString());
            return;
        }
        C5WZ c5wz = (C5WZ) interfaceC164647mX;
        if (c5wz != null) {
            C41996JtR c41996JtR = (C41996JtR) AbstractC272018e.A05(115537);
            ImmutableList immutableList = c5wz.A01;
            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                Photo photo = (Photo) it.next();
                String str = photo.A0G;
                C24750yX.A0C(str);
                arrayListA1R.add(new C23927BRe(str, photo.A0F, photo.A0D));
            }
            c41996JtR.A07(C41681s6.A00(c41681s6), this.A00, arrayListA1R, new C22611AoV(c209489xe, 20), false);
        }
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
