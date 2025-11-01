package p000X;

import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.omnistore.CollectionName;
import com.facebook.omnistore.Delta;
import com.facebook.omnistore.IndexedFields;
import com.facebook.omnistore.Omnistore;
import com.facebook.omnistore.QueueIdentifier;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.2k9 */
/* loaded from: classes2.dex */
public final class C58702k9 implements Omnistore.CollectionIndexerFunction, Omnistore.DeltaClusterCallback, Omnistore.DeltaReceivedCallback, Omnistore.SnapshotStateChangedCallback {
    public final C0NH A00 = (C0NH) C272118f.A01(65727);
    public final HashMap A01 = new HashMap();
    public final HashMap A02 = new HashMap();

    private ArrayList A00(QueueIdentifier queueIdentifier) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        synchronized (this) {
            Iterator itA10 = AnonymousClass001.A10(this.A01);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                if (((CollectionName) entryA13.getKey()).getQueueIdentifier().equals(queueIdentifier)) {
                    arrayListA0t.add((InterfaceC76413fH) entryA13.getValue());
                }
            }
        }
        return arrayListA0t;
    }

    @Override // com.facebook.omnistore.Omnistore.CollectionIndexerFunction
    public IndexedFields getIndexedFields(CollectionName collectionName, String str, String str2, ByteBuffer byteBuffer) {
        InterfaceC76413fH interfaceC76413fH;
        try {
            synchronized (this) {
                interfaceC76413fH = (InterfaceC76413fH) this.A01.get(collectionName);
            }
            return interfaceC76413fH == null ? new IndexedFields() : interfaceC76413fH.BT6(str, byteBuffer);
        } catch (Throwable th) {
            this.A00.softReport(AbstractC10760Rg.A0Z("Exception thrown while indexing omnistore object for collection ", collectionName.getLabel()), th);
            return new IndexedFields();
        }
    }

    @Override // com.facebook.omnistore.Omnistore.DeltaClusterCallback
    public void onDeltaClusterEnded(int i, QueueIdentifier queueIdentifier) {
        queueIdentifier.toString();
        Iterator it = A00(queueIdentifier).iterator();
        while (it.hasNext()) {
            ((InterfaceC76413fH) it.next()).Bzx();
        }
    }

    @Override // com.facebook.omnistore.Omnistore.DeltaClusterCallback
    public void onDeltaClusterStarted(int i, long j, QueueIdentifier queueIdentifier) {
        queueIdentifier.toString();
        Iterator it = A00(queueIdentifier).iterator();
        while (it.hasNext()) {
            ((InterfaceC76413fH) it.next()).Bzy();
        }
    }

    @Override // com.facebook.omnistore.Omnistore.DeltaReceivedCallback
    public void onDeltaReceived(Delta[] deltaArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        InterfaceC76413fH interfaceC76413fH;
        ReqContext reqContext;
        int length = deltaArr.length;
        HashMap mapA0w = AnonymousClass001.A0w();
        for (Delta delta : deltaArr) {
            int status = delta.getStatus();
            if (status == 1 || status == 4) {
                CollectionName collectionName = delta.getCollectionName();
                AbstractCollection abstractCollectionA0u = (AbstractCollection) mapA0w.get(collectionName);
                if (abstractCollectionA0u == null) {
                    abstractCollectionA0u = AnonymousClass001.A0u(length);
                    mapA0w.put(collectionName, abstractCollectionA0u);
                }
                abstractCollectionA0u.add(delta);
            }
        }
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            synchronized (this) {
                interfaceC76413fH = (InterfaceC76413fH) this.A01.get(entryA13.getKey());
            }
            synchronized (this) {
                reqContext = (ReqContext) this.A02.get(entryA13.getKey());
            }
            if (interfaceC76413fH != null) {
                if (reqContext != null) {
                    ReqContext reqContextA02 = C03H.A02(reqContext, "CollectionCallbackRegistration", ReqContextTypeResolver.resolveName("omnistore"));
                    try {
                        interfaceC76413fH.Bzz((List) entryA13.getValue());
                        if (reqContextA02 != null) {
                            reqContextA02.close();
                        }
                    } catch (Throwable th) {
                        if (reqContextA02 != null) {
                            try {
                                reqContextA02.close();
                                throw th;
                            } catch (Throwable th2) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                throw th;
                            }
                        }
                        throw th;
                    }
                } else {
                    interfaceC76413fH.Bzz((List) entryA13.getValue());
                }
            }
        }
    }

    @Override // com.facebook.omnistore.Omnistore.SnapshotStateChangedCallback
    public void onSnapshotStateChanged(CollectionName collectionName, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        InterfaceC76413fH interfaceC76413fH;
        ReqContext reqContext;
        synchronized (this) {
            interfaceC76413fH = (InterfaceC76413fH) this.A01.get(collectionName);
        }
        synchronized (this) {
            reqContext = (ReqContext) this.A02.get(collectionName);
        }
        if (interfaceC76413fH != null) {
            if (reqContext == null) {
                interfaceC76413fH.CUz(i);
                return;
            }
            ReqContext reqContextA02 = C03H.A02(reqContext, "CollectionCallbackRegistration", ReqContextTypeResolver.resolveName("omnistore"));
            try {
                interfaceC76413fH.CUz(i);
                if (reqContextA02 != null) {
                    reqContextA02.close();
                }
            } catch (Throwable th) {
                if (reqContextA02 != null) {
                    try {
                        reqContextA02.close();
                        throw th;
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        throw th;
                    }
                }
                throw th;
            }
        }
    }
}
