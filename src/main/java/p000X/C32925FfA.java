package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.FfA */
/* loaded from: classes7.dex */
public final class C32925FfA {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public final MutableLiveData A00(FbUserSession fbUserSession, ThreadKey threadKey, ImmutableList immutableList, String str, String str2) {
        C24750yX.A0G(immutableList, 3);
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        C32860FdX c32860FdX = (C32860FdX) C273418w.A0D(this.A02);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(AbstractC93754aD.A0t(AbstractC22363AkO.A0p(it)));
        }
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(MinidumpReader.MODULE_FULL_SIZE);
        c58472jeA0H.A0A(C18M.A00(2159), str);
        c58472jeA0H.A0B(C18M.A00(2160), arrayListA1R);
        c58472jeA0H.A0A("entry_point", str2);
        ListenableFuture listenableFutureA00 = c32860FdX.A00(fbUserSession, c58472jeA0H, threadKey);
        C273418w.A0J(this.A05, ED8.A00(this, mutableLiveDataA0A, 11), listenableFutureA00);
        return mutableLiveDataA0A;
    }
}
