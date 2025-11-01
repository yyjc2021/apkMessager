package p000X;

import android.util.SparseArray;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterManagerImpl;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.FilterGroup;

/* renamed from: X.R2m, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54362R2m implements InterfaceC55982Rti {
    public final SparseArray A00;
    public final FilterGroup A01;
    public final InterfaceC55631Rlt A02;

    public C54362R2m(FilterGroup filterGroup, InterfaceC55631Rlt interfaceC55631Rlt) {
        C18P.A1I(filterGroup, interfaceC55631Rlt);
        this.A01 = filterGroup;
        this.A02 = interfaceC55631Rlt;
        this.A00 = AbstractC36435HSq.A0f();
    }

    @Override // p000X.InterfaceC55982Rti
    public void A96(FilterManagerImpl filterManagerImpl) {
        FilterGroup filterGroup = this.A01;
        if (filterManagerImpl.mCachedModel != filterGroup) {
            filterManagerImpl.mCachedModel = filterGroup;
            filterManagerImpl.createFilterGroup();
        }
        SparseArray sparseArray = this.A00;
        SparseArray sparseArray2 = filterGroup.A00;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            Object objValueAt = sparseArray.valueAt(i);
            Object obj = sparseArray2.get(iKeyAt);
            if (objValueAt != null && obj == null) {
                filterManagerImpl.unsetFilterGroupPosition(iKeyAt);
                sparseArray.put(iKeyAt, null);
            }
        }
        int size2 = sparseArray2.size();
        while (true) {
            size2--;
            if (-1 >= size2) {
                return;
            }
            int iKeyAt2 = sparseArray2.keyAt(size2);
            FilterModel filterModel = (FilterModel) sparseArray2.valueAt(size2);
            if (filterModel != null) {
                InterfaceC55982Rti interfaceC55982RtiAos = (InterfaceC55982Rti) sparseArray.get(iKeyAt2);
                if (interfaceC55982RtiAos == null) {
                    interfaceC55982RtiAos = this.A02.Aos(filterModel);
                    sparseArray.put(iKeyAt2, interfaceC55982RtiAos);
                    FilterManagerImpl subFilterManager = filterManagerImpl.getSubFilterManager(iKeyAt2);
                    C24750yX.A0F(interfaceC55982RtiAos);
                    interfaceC55982RtiAos.A96(subFilterManager);
                    filterManagerImpl.syncFilterGroupPosition(iKeyAt2);
                    filterManagerImpl.setFilterGroupPositionEnabled(iKeyAt2, filterModel.isEnabled());
                    filterManagerImpl.setFilterUseOutputFromGroup(iKeyAt2, !filterModel.hasOutputDescriptor());
                    filterManagerImpl.setFilterUseInputFromGroup(iKeyAt2, !filterModel.hasInputDescriptor());
                } else {
                    if (interfaceC55982RtiAos.Aor() != filterModel) {
                        filterManagerImpl.unsetFilterGroupPosition(iKeyAt2);
                        interfaceC55982RtiAos = this.A02.Aos(filterModel);
                        sparseArray.put(iKeyAt2, interfaceC55982RtiAos);
                    }
                    FilterManagerImpl subFilterManager2 = filterManagerImpl.getSubFilterManager(iKeyAt2);
                    C24750yX.A0F(interfaceC55982RtiAos);
                    interfaceC55982RtiAos.A96(subFilterManager2);
                    filterManagerImpl.syncFilterGroupPosition(iKeyAt2);
                    filterManagerImpl.setFilterGroupPositionEnabled(iKeyAt2, filterModel.isEnabled());
                    filterManagerImpl.setFilterUseOutputFromGroup(iKeyAt2, !filterModel.hasOutputDescriptor());
                    filterManagerImpl.setFilterUseInputFromGroup(iKeyAt2, !filterModel.hasInputDescriptor());
                }
            }
        }
    }

    @Override // p000X.InterfaceC55982Rti
    public void A9B(FilterManagerImpl filterManagerImpl, InterfaceC55858RrB interfaceC55858RrB, Long l) {
        SparseArray sparseArray = this.A00;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            InterfaceC55982Rti interfaceC55982Rti = (InterfaceC55982Rti) sparseArray.get(iKeyAt);
            FilterManagerImpl subFilterManager = filterManagerImpl.getSubFilterManager(iKeyAt);
            if (interfaceC55982Rti != null) {
                interfaceC55982Rti.A9B(subFilterManager, interfaceC55858RrB, l);
            }
        }
    }

    @Override // p000X.InterfaceC55982Rti
    public void A9J(FilterManagerImpl filterManagerImpl, float[] fArr, float[] fArr2) {
        AbstractC93764aE.A13(filterManagerImpl, fArr, fArr2);
        SparseArray sparseArray = this.A00;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            InterfaceC55982Rti interfaceC55982Rti = (InterfaceC55982Rti) sparseArray.get(iKeyAt);
            if (interfaceC55982Rti != null) {
                interfaceC55982Rti.A9J(filterManagerImpl.getSubFilterManager(iKeyAt), fArr, fArr2);
            }
        }
    }

    @Override // p000X.InterfaceC55982Rti
    public void A9K(FilterManagerImpl filterManagerImpl, float f, int i, int i2) {
        SparseArray sparseArray = this.A00;
        int size = sparseArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            int iKeyAt = sparseArray.keyAt(i3);
            InterfaceC55982Rti interfaceC55982Rti = (InterfaceC55982Rti) sparseArray.get(iKeyAt);
            if (interfaceC55982Rti != null) {
                interfaceC55982Rti.A9K(filterManagerImpl.getSubFilterManager(iKeyAt), f, i, i2);
            }
        }
    }

    @Override // p000X.InterfaceC55982Rti
    public void A9L(FilterManagerImpl filterManagerImpl) {
        C24750yX.A0G(filterManagerImpl, 0);
        SparseArray sparseArray = this.A00;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            InterfaceC55982Rti interfaceC55982Rti = (InterfaceC55982Rti) sparseArray.valueAt(i);
            if (interfaceC55982Rti != null) {
                interfaceC55982Rti.A9L(filterManagerImpl.getSubFilterManager(iKeyAt));
            }
        }
    }

    @Override // p000X.InterfaceC55982Rti
    public FilterModel Aor() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55982Rti
    public int BEs() {
        SparseArray sparseArray = this.A00;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            InterfaceC55982Rti interfaceC55982Rti = (InterfaceC55982Rti) sparseArray.get(sparseArray.keyAt(i));
            if (interfaceC55982Rti != null) {
                return interfaceC55982Rti.BEs();
            }
        }
        return 0;
    }

    @Override // p000X.InterfaceC55982Rti
    public int BF1() {
        SparseArray sparseArray = this.A00;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            InterfaceC55982Rti interfaceC55982Rti = (InterfaceC55982Rti) sparseArray.get(sparseArray.keyAt(i));
            if (interfaceC55982Rti != null) {
                return interfaceC55982Rti.BF1();
            }
        }
        return 0;
    }

    @Override // p000X.InterfaceC55982Rti
    public float getAspectRatio() {
        SparseArray sparseArray = this.A00;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            InterfaceC55982Rti interfaceC55982Rti = (InterfaceC55982Rti) sparseArray.get(sparseArray.keyAt(i));
            if (interfaceC55982Rti != null) {
                return interfaceC55982Rti.getAspectRatio();
            }
        }
        return 0.0f;
    }
}
