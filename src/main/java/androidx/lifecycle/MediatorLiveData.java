package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0SG;

/* loaded from: classes2.dex */
public class MediatorLiveData extends MutableLiveData {
    public C0SG mSources = new C0SG();

    public class Source implements Observer {
        public final LiveData mLiveData;
        public final Observer mObserver;
        public int mVersion = -1;

        public Source(LiveData liveData, Observer observer) {
            this.mLiveData = liveData;
            this.mObserver = observer;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object obj) {
            int i = this.mVersion;
            int i2 = this.mLiveData.mVersion;
            if (i != i2) {
                this.mVersion = i2;
                this.mObserver.onChanged(obj);
            }
        }
    }

    public void addSource(LiveData liveData, Observer observer) {
        if (liveData == null) {
            throw AnonymousClass001.A0R("source cannot be null");
        }
        Source source = new Source(liveData, observer);
        Source source2 = (Source) this.mSources.A02(liveData, source);
        if (source2 != null) {
            if (source2.mObserver != observer) {
                throw AnonymousClass001.A0L("This source was already added with the different observer");
            }
        } else if (hasActiveObservers()) {
            source.mLiveData.observeForever(source);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        Iterator it = this.mSources.iterator();
        while (it.hasNext()) {
            Source source = (Source) ((Map.Entry) it.next()).getValue();
            source.mLiveData.observeForever(source);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        Iterator it = this.mSources.iterator();
        while (it.hasNext()) {
            Source source = (Source) ((Map.Entry) it.next()).getValue();
            source.mLiveData.removeObserver(source);
        }
    }

    public void removeSource(LiveData liveData) {
        Source source = (Source) this.mSources.A01(liveData);
        if (source != null) {
            source.mLiveData.removeObserver(source);
        }
    }
}
