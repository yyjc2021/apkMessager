package p000X;

import android.content.Context;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.85c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1727885c implements InterfaceC22189AhI {
    public final List A00;

    public C1727885c(List list) {
        C24750yX.A0G(list, 1);
        this.A00 = list;
    }

    @Override // p000X.InterfaceC22189AhI
    public C1282862g B3z(Context context, Integer num) {
        C24750yX.A0G(num, 1);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            C1282862g c1282862gB3z = ((InterfaceC22189AhI) ((C0K4) it.next()).getValue()).B3z(context, num);
            if (c1282862gB3z != null) {
                return c1282862gB3z;
            }
        }
        return null;
    }

    @Override // p000X.InterfaceC22189AhI
    public C1282862g B59(Context context, Photo photo) {
        C24750yX.A0G(photo, 1);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            C1282862g c1282862gB59 = ((InterfaceC22189AhI) ((C0K4) it.next()).getValue()).B59(context, photo);
            if (c1282862gB59 != null) {
                return c1282862gB59;
            }
        }
        return null;
    }

    @Override // p000X.InterfaceC22189AhI
    public C1282862g BAz(Context context, Integer num, Integer num2) {
        return null;
    }
}
