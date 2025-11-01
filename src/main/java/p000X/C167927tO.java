package p000X;

import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7tO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167927tO implements EC8 {
    public LinkedHashMap A00;
    public List A01;
    public final AtomicBoolean A02;
    public final Function1 A03;
    public final EC8 A04;
    public final ExecutorService A05;

    public C167927tO(EC8 ec8, ExecutorService executorService, Function1 function1) {
        C24750yX.A0G(executorService, 2);
        this.A04 = ec8;
        this.A05 = executorService;
        this.A03 = function1;
        this.A02 = new AtomicBoolean(false);
        this.A01 = new ArrayList();
    }

    @Override // p000X.InterfaceC146526si
    public ListenableFuture AWD(Bundle bundle) {
        Collection collectionValues;
        C24750yX.A0G(bundle, 0);
        if (!this.A02.getAndSet(true)) {
            ListenableFuture listenableFutureAWD = this.A04.AWD(bundle);
            C1E6.A0E(new C8sM(this, 16), listenableFutureAWD, this.A05);
            return listenableFutureAWD;
        }
        List listA0t = this.A01;
        if (listA0t == null) {
            LinkedHashMap linkedHashMap = this.A00;
            if (linkedHashMap == null || (collectionValues = linkedHashMap.values()) == null) {
                listA0t = AnonymousClass001.A0t();
            } else {
                listA0t = AnonymousClass001.A0v(collectionValues);
                C0XM.A0D(listA0t);
            }
            this.A01 = listA0t;
        }
        ListenableFuture listenableFutureA09 = C1E6.A09(listA0t);
        C24750yX.A0C(listenableFutureA09);
        return listenableFutureA09;
    }

    @Override // p000X.EC8
    public void Co0(Object obj) {
        this.A04.Co0(obj);
        LinkedHashMap linkedHashMap = this.A00;
        if (linkedHashMap != null) {
            this.A01 = null;
            linkedHashMap.remove(this.A03.invoke(obj));
        }
    }

    @Override // p000X.EC8
    @NeverInline
    public void add(Object obj) {
        this.A04.add(obj);
        LinkedHashMap linkedHashMap = this.A00;
        if (linkedHashMap != null) {
            this.A01 = null;
            Object objInvoke = this.A03.invoke(obj);
            linkedHashMap.remove(objInvoke);
            linkedHashMap.put(objInvoke, obj);
        }
    }
}
