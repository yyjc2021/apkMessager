package com.fasterxml.jackson.databind.deser.std;

import java.util.Collection;
import java.util.concurrent.ArrayBlockingQueue;
import p000X.AbstractC78133k5;
import p000X.AnonymousClass001;
import p000X.C4MV;

/* loaded from: classes3.dex */
public class ArrayBlockingQueueDeserializer extends CollectionDeserializer {
    public static final long serialVersionUID = 1;

    @Override // com.fasterxml.jackson.databind.deser.std.CollectionDeserializer
    public Collection A15(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Collection collection) {
        if (collection == null) {
            collection = AnonymousClass001.A0t();
        }
        super.A15(abstractC78133k5, c4mv, collection);
        return collection.isEmpty() ? new ArrayBlockingQueue(1, false) : new ArrayBlockingQueue(collection.size(), false, collection);
    }
}
