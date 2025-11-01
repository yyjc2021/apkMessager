package p000X;

import android.net.Uri;
import android.os.Bundle;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.79S, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C79S {
    public static Comparator A02 = new C56262RzE(9);
    public final int A00;
    public final Uri A01;

    public C79S(Uri uri, int i) {
        this.A01 = uri;
        this.A00 = i;
    }

    public void A00() {
        if (this instanceof C104424ur) {
            ((C104424ur) this).A00 = false;
            return;
        }
        if (this instanceof C104364ul) {
            C104364ul c104364ul = (C104364ul) this;
            c104364ul.A01.A02.clear();
            c104364ul.A00 = false;
        } else if (this instanceof C104404up) {
            ((C104404up) this).A00 = false;
        } else {
            ((C104414uq) this).A01.clear();
        }
    }

    public void A01(Bundle bundle) {
        if (this instanceof C104404up) {
            C104404up c104404up = (C104404up) this;
            String path = AbstractC104354uk.A08.getPath();
            if (path != null) {
                c104404up.A00 = bundle.getBoolean(path, false);
                return;
            }
            return;
        }
        if (this instanceof C104414uq) {
            C104414uq c104414uq = (C104414uq) this;
            Map map = c104414uq.A01;
            map.clear();
            Bundle bundle2 = bundle.getBundle(((C79S) c104414uq).A01.getAuthority());
            Iterator itA0z = AnonymousClass001.A0z(bundle2);
            while (itA0z.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0z);
                map.put(strA0h, C27C.A04(bundle2.getStringArrayList(strA0h)));
            }
            return;
        }
        if (this instanceof C104424ur) {
            ((C104424ur) this).A00 = bundle.getBoolean("is_extension_expanded_and_notifications_enabled", false);
            return;
        }
        C104364ul c104364ul = (C104364ul) this;
        C104374um c104374um = c104364ul.A01;
        Set set = c104374um.A02;
        set.clear();
        String str = c104374um.A01;
        ArrayList<String> stringArrayList = bundle.getStringArrayList(str);
        if (stringArrayList == null) {
            C18960nH.A0B(C104374um.class, "%s should not be null in the bundle, it happened because some bad upgrade had happened.", str);
        } else {
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                set.add(it.next());
            }
        }
        String path2 = AbstractC104354uk.A00.getPath();
        Preconditions.checkNotNull(path2);
        c104364ul.A00 = bundle.getBoolean(path2, false);
    }

    public void A02(Bundle bundle) {
        String path;
        boolean z;
        if (this instanceof C104414uq) {
            C104414uq c104414uq = (C104414uq) this;
            Bundle bundleA0G = C18N.A0G();
            Iterator itA12 = AnonymousClass001.A12(c104414uq.A01);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                bundleA0G.putStringArrayList(AnonymousClass001.A0j(entryA13), AbstractC29301Ir.A02((Iterable) entryA13.getValue()));
            }
            bundle.putBundle(((C79S) c104414uq).A01.getAuthority(), bundleA0G);
            return;
        }
        if (this instanceof C104364ul) {
            C104364ul c104364ul = (C104364ul) this;
            C104374um c104374um = c104364ul.A01;
            bundle.putStringArrayList(c104374um.A01, AbstractC29301Ir.A02(c104374um.A02));
            path = AbstractC104354uk.A00.getPath();
            if (path == null) {
                Preconditions.checkNotNull(path);
                throw C0RU.createAndThrow();
            }
            z = c104364ul.A00;
        } else if (this instanceof C104404up) {
            C104404up c104404up = (C104404up) this;
            path = AbstractC104354uk.A08.getPath();
            if (path == null) {
                return;
            } else {
                z = c104404up.A00;
            }
        } else {
            path = "is_extension_expanded_and_notifications_enabled";
            z = ((C104424ur) this).A00;
        }
        bundle.putBoolean(path, z);
    }
}
