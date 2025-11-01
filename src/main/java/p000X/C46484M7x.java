package p000X;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.M7x, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46484M7x extends L7I {
    @Override // p000X.AbstractC89914Hj
    public final /* bridge */ /* synthetic */ List A00(Object obj) {
        GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
        return googleSignInOptions == null ? Collections.emptyList() : AnonymousClass001.A0v(googleSignInOptions.A08);
    }

    @Override // p000X.L7I
    public final /* synthetic */ InterfaceC880048b A01(Context context, Looper looper, C4H9 c4h9, InterfaceC881648u interfaceC881648u, C34951f2 c34951f2, Object obj) {
        HashSet hashSetA0x;
        HashMap mapA0w;
        GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
        C46495M8k c46495M8k = new C46495M8k(context, looper, c4h9, interfaceC881648u, c34951f2, 91);
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        String str = null;
        Account account = null;
        String str2 = null;
        if (googleSignInOptions != null) {
            Parcelable.Creator creator = GoogleSignInOptions.CREATOR;
            hashSetA0x = C18N.A0y(googleSignInOptions.A08);
            z = googleSignInOptions.A09;
            z2 = googleSignInOptions.A0A;
            z3 = googleSignInOptions.A05;
            str = googleSignInOptions.A01;
            account = googleSignInOptions.A00;
            str2 = googleSignInOptions.A02;
            ArrayList arrayList = googleSignInOptions.A04;
            mapA0w = AnonymousClass001.A0w();
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable = (GoogleSignInOptionsExtensionParcelable) it.next();
                    mapA0w.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.A01), googleSignInOptionsExtensionParcelable);
                }
            }
        } else {
            hashSetA0x = AnonymousClass001.A0x();
            mapA0w = AnonymousClass001.A0w();
        }
        String strA00 = NB7.A00();
        Set set = c34951f2.A05;
        if (!set.isEmpty()) {
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                hashSetA0x.add(it2.next());
                hashSetA0x.addAll(Arrays.asList(new Scope[0]));
            }
        }
        c46495M8k.A00 = AbstractC47418Mhn.A00(account, str, str2, strA00, mapA0w, hashSetA0x, z, z2, z3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46495M8k;
    }
}
