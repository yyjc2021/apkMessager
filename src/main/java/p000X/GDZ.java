package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.widget.Toast;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class GDZ {
    public Context A00;
    public Toast A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;
    public C1289265n A04;
    public InterfaceC12750aj A05;

    public static boolean A00(User user, Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (user.A17.equals(C18N.A0Z(it).A17)) {
                return true;
            }
        }
        return false;
    }

    public ListenableFuture A01(FbUserSession fbUserSession, CreateCustomizableGroupParams createCustomizableGroupParams, boolean z) {
        return ((C34591Gc2) C1C7.A03(this.A03, fbUserSession, 100187)).A01(createCustomizableGroupParams, z);
    }

    public void A02(Context context) throws Resources.NotFoundException {
        Resources resources = this.A00.getResources();
        this.A02.get();
        String string = resources.getString(2132030542);
        Toast toast = this.A01;
        if (toast != null) {
            toast.cancel();
        }
        Toast toastMakeText = Toast.makeText(context.getApplicationContext(), string, 1);
        this.A01 = toastMakeText;
        toastMakeText.setGravity(17, 0, 0);
        this.A01.show();
    }

    public void A03(ServiceException serviceException) {
        C125865w9 c125865w9 = (C125865w9) this.A05.get();
        Context context = this.A00;
        context.getResources();
        c125865w9.A02(new GRP(null, GUS.A00(this, 29), serviceException, null, AbstractC22360AkL.A0q(context), -1));
    }
}
