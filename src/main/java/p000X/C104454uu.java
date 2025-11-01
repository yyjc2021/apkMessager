package p000X;

import android.os.Bundle;
import android.os.Messenger;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;

/* renamed from: X.4uu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C104454uu {
    public Messenger A00;
    public final int A01;
    public final C17890lF A02;

    public C104454uu(Messenger messenger, C17890lF c17890lF, int i) {
        this.A00 = messenger;
        this.A01 = i;
        this.A02 = c17890lF;
    }

    public static C104454uu A00(Bundle bundle) {
        Messenger messenger = (Messenger) bundle.getParcelable("key_messenger");
        if (messenger != null) {
            int i = bundle.getInt("key_pid", -1);
            if (i == -1) {
                throw AnonymousClass001.A0L("The pid is not in the bundle passed in");
            }
            String string = bundle.getString("key_process_name");
            if (string != null) {
                return new C104454uu(messenger, C17890lF.A01(string), i);
            }
            Preconditions.checkNotNull(string, "The process name is not in the bundle passed in");
        } else {
            Preconditions.checkNotNull(messenger, "The messenger is not in the bundle passed in");
        }
        throw C0RU.createAndThrow();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C104454uu) && this.A01 == ((C104454uu) obj).A01;
    }

    public int hashCode() {
        return this.A01;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("messenger: ", this.A00);
        stringHelper.add("pid: ", this.A01);
        stringHelper.add("process name:", this.A02);
        return stringHelper.toString();
    }
}
