package p000X;

import com.facebook.omnistore.CollectionName;
import com.facebook.omnistore.IndexedFields;
import com.facebook.omnistore.Omnistore;
import java.nio.ByteBuffer;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AFK implements Omnistore.CollectionIndexerFunction {
    public final /* synthetic */ C21073A1j A00;

    public AFK(C21073A1j c21073A1j) {
        this.A00 = c21073A1j;
    }

    @Override // com.facebook.omnistore.Omnistore.CollectionIndexerFunction
    public IndexedFields getIndexedFields(CollectionName collectionName, String str, String str2, ByteBuffer byteBuffer) {
        IndexedFields indexedFields = new IndexedFields();
        AAK aak = new AAK();
        aak.A00 = indexedFields;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C176568Mi.A02(aak);
        return indexedFields;
    }
}
