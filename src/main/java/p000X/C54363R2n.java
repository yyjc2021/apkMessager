package p000X;

import android.graphics.Point;
import android.opengl.Matrix;
import android.util.SparseArray;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterManagerImpl;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.FilterChain;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.transformmatrix.model.TransformMatrixParams;

/* renamed from: X.R2n */
/* loaded from: classes10.dex */
public final class C54363R2n implements InterfaceC55982Rti {
    public final SparseArray A00;
    public final FilterChain A01;
    public final InterfaceC55631Rlt A02;
    public final float[] A03;
    public final float[] A04;

    public C54363R2n(FilterChain filterChain, InterfaceC55631Rlt interfaceC55631Rlt) {
        C24750yX.A0G(filterChain, 1);
        this.A01 = filterChain;
        this.A02 = interfaceC55631Rlt;
        this.A00 = AbstractC36435HSq.A0f();
        float[] fArr = new float[16];
        this.A03 = fArr;
        this.A04 = new float[16];
        Matrix.setIdentityM(fArr, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x008d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x003e A[SYNTHETIC] */
    @Override // p000X.InterfaceC55982Rti
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A96(FilterManagerImpl filterManagerImpl) {
        Point point;
        FilterChain filterChain = this.A01;
        if (filterManagerImpl.mCachedModel != filterChain) {
            filterManagerImpl.mCachedModel = filterChain;
            filterManagerImpl.createFilterChain();
        }
        SparseArray sparseArray = this.A00;
        SparseArray sparseArray2 = filterChain.A04;
        filterManagerImpl.setUseInputFromChain(filterChain.A02);
        filterManagerImpl.setUseOutputFromChain(filterChain.A03);
        int size = sparseArray.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(size);
            Object objValueAt = sparseArray.valueAt(size);
            Object obj = sparseArray2.get(iKeyAt);
            if (objValueAt != null && obj == null) {
                filterManagerImpl.unsetFilterChainPosition(iKeyAt);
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
                    filterManagerImpl.syncFilterChainPosition(iKeyAt2);
                    filterManagerImpl.setFilterChainPositionEnabled(iKeyAt2, filterModel.isEnabled());
                    filterManagerImpl.setFilterChainPositionOverlay(iKeyAt2, filterModel.isOverlay());
                    point = (Point) filterChain.A05.get(iKeyAt2);
                    if (point == null) {
                        filterManagerImpl.setFilterChainOutputSize(iKeyAt2, point.x, point.y);
                    }
                } else {
                    if (interfaceC55982RtiAos.Aor() != filterModel) {
                        filterManagerImpl.unsetFilterChainPosition(iKeyAt2);
                        interfaceC55982RtiAos = this.A02.Aos(filterModel);
                        sparseArray.put(iKeyAt2, interfaceC55982RtiAos);
                    }
                    FilterManagerImpl subFilterManager2 = filterManagerImpl.getSubFilterManager(iKeyAt2);
                    C24750yX.A0F(interfaceC55982RtiAos);
                    interfaceC55982RtiAos.A96(subFilterManager2);
                    filterManagerImpl.syncFilterChainPosition(iKeyAt2);
                    filterManagerImpl.setFilterChainPositionEnabled(iKeyAt2, filterModel.isEnabled());
                    filterManagerImpl.setFilterChainPositionOverlay(iKeyAt2, filterModel.isOverlay());
                    point = (Point) filterChain.A05.get(iKeyAt2);
                    if (point == null) {
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC55982Rti
    public void A9B(FilterManagerImpl filterManagerImpl, InterfaceC55858RrB interfaceC55858RrB, Long l) {
        if (this.A01.A00) {
            SparseArray sparseArray = this.A00;
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                InterfaceC55982Rti interfaceC55982Rti = (InterfaceC55982Rti) sparseArray.valueAt(i);
                if (interfaceC55982Rti != null) {
                    interfaceC55982Rti.A9B(filterManagerImpl.getSubFilterManager(iKeyAt), interfaceC55858RrB, l);
                }
            }
        }
    }

    @Override // p000X.InterfaceC55982Rti
    public void A9J(FilterManagerImpl filterManagerImpl, float[] fArr, float[] fArr2) {
        AbstractC93764aE.A13(filterManagerImpl, fArr, fArr2);
        SparseArray sparseArray = this.A00;
        int size = sparseArray.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            InterfaceC55982Rti interfaceC55982Rti = (InterfaceC55982Rti) sparseArray.get(iKeyAt);
            if (interfaceC55982Rti != null) {
                if (z || !interfaceC55982Rti.Aor().isEnabled()) {
                    FilterManagerImpl subFilterManager = filterManagerImpl.getSubFilterManager(iKeyAt);
                    float[] fArr3 = QV6.A01;
                    interfaceC55982Rti.A9J(subFilterManager, fArr3, fArr3);
                } else {
                    interfaceC55982Rti.A9J(filterManagerImpl.getSubFilterManager(iKeyAt), fArr, fArr2);
                    z = true;
                }
            }
        }
    }

    @Override // p000X.InterfaceC55982Rti
    public void A9K(FilterManagerImpl filterManagerImpl, float f, int i, int i2) {
        ValueMapFilterModel valueMapFilterModel;
        Float fValueOf;
        int i3;
        float f2 = i / i2;
        TransformMatrixParams transformMatrixParams = this.A01.A06;
        float f3 = transformMatrixParams.A07;
        boolean z = transformMatrixParams.A0E;
        float f4 = f3 / (z ? transformMatrixParams.A03 : 1.0f);
        float f5 = transformMatrixParams.A06 - (z ? transformMatrixParams.A02 : 0.0f);
        float f6 = transformMatrixParams.A08 - (z ? transformMatrixParams.A04 : 0.0f);
        float f7 = transformMatrixParams.A09 - (z ? transformMatrixParams.A05 : 0.0f);
        float aspectRatio = getAspectRatio();
        float[] fArr = this.A03;
        Matrix.setIdentityM(fArr, 0);
        Matrix.scaleM(fArr, 0, 1.0f, f2, 1.0f);
        Matrix.translateM(fArr, 0, 0.0f, 0.0f, 0.0f);
        Matrix.rotateM(fArr, 0, 0.0f, 0.0f, 0.0f, 1.0f);
        Matrix.scaleM(fArr, 0, f, f, f);
        Matrix.translateM(fArr, 0, f6, f7, 0.0f);
        Matrix.rotateM(fArr, 0, f5, 0.0f, 0.0f, 1.0f);
        Matrix.scaleM(fArr, 0, f4, f4, f4);
        float f8 = 1.0f / aspectRatio;
        Matrix.scaleM(fArr, 0, 1.0f, f8, 1.0f);
        float[] fArr2 = this.A04;
        Matrix.setIdentityM(fArr2, 0);
        Matrix.scaleM(fArr2, 0, 1.0f, f2, 1.0f);
        float f9 = 0.0f / 2.0f;
        Matrix.translateM(fArr2, 0, f9, f9, 0.0f);
        Matrix.rotateM(fArr2, 0, 0.0f, 0.0f, 0.0f, 1.0f);
        Matrix.scaleM(fArr2, 0, f, f, f);
        Matrix.translateM(fArr2, 0, f6 / 2.0f, f7 / 2.0f, 0.0f);
        Matrix.scaleM(fArr2, 0, f4, f4, f4);
        Matrix.rotateM(fArr2, 0, f5, 0.0f, 0.0f, 1.0f);
        Matrix.scaleM(fArr2, 0, 1.0f, f8, 1.0f);
        float f10 = (f4 * f) / (transformMatrixParams.A0E ? 1.0f : transformMatrixParams.A03);
        float[] fArr3 = {f10, f10};
        SparseArray sparseArray = this.A00;
        int size = sparseArray.size();
        boolean z2 = true;
        for (int i4 = 0; i4 < size; i4++) {
            int iKeyAt = sparseArray.keyAt(i4);
            InterfaceC55982Rti interfaceC55982Rti = (InterfaceC55982Rti) sparseArray.get(iKeyAt);
            if (interfaceC55982Rti != null) {
                FilterModel filterModelAor = interfaceC55982Rti.Aor();
                if ((filterModelAor instanceof FilterChain) && ((FilterChain) filterModelAor).A08) {
                    int iMax = Math.max(i, i2);
                    float f11 = iMax;
                    if (aspectRatio > 1.0f) {
                        i3 = (int) (f11 / aspectRatio);
                    } else {
                        i3 = iMax;
                        iMax = (int) (f11 * aspectRatio);
                    }
                    FilterModel filterModel = (FilterModel) ((FilterChain) filterModelAor).A04.get(0);
                    if (filterModel != null) {
                        TransformMatrixParams transformMatrixParams2 = filterModel.getTransformMatrixParams();
                        transformMatrixParams2.A0J = true;
                        transformMatrixParams2.A0B = iMax;
                        transformMatrixParams2.A0A = i3;
                        QSf.A01(filterModel, fArr2);
                    }
                    FilterModel filterModel2 = (FilterModel) ((FilterChain) filterModelAor).A04.get(1);
                    if (filterModel2 != null) {
                        filterModel2.getTransformMatrixParams().A0I = true;
                        QSf.A00(filterModel2, fArr);
                    }
                } else if (!filterModelAor.getTransformMatrixParams().A0I && !filterModelAor.getTransformMatrixParams().A0J && transformMatrixParams.A0C == C0RG.A0C) {
                    QSf.A00(filterModelAor, fArr);
                    if (filterModelAor instanceof ValueMapFilterModel) {
                        valueMapFilterModel = (ValueMapFilterModel) filterModelAor;
                        fValueOf = Float.valueOf(aspectRatio);
                        valueMapFilterModel.A04("aspectRatio", fValueOf);
                        valueMapFilterModel.A07("scale", fArr3);
                    }
                } else if (filterModelAor instanceof ValueMapFilterModel) {
                    valueMapFilterModel = (ValueMapFilterModel) filterModelAor;
                    fValueOf = Float.valueOf(f2);
                    valueMapFilterModel.A04("aspectRatio", fValueOf);
                    valueMapFilterModel.A07("scale", fArr3);
                }
                if (!z2 || filterModelAor.getTransformMatrixParams().A0J) {
                    TransformMatrixParams transformMatrixParams3 = filterModelAor.getTransformMatrixParams();
                    if (!transformMatrixParams3.A0I && !transformMatrixParams3.A0J && transformMatrixParams.A0D == C0RG.A0C) {
                        QSf.A01(filterModelAor, fArr2);
                    } else if (transformMatrixParams3.A0J) {
                        int iBF1 = BF1();
                        int iBEs = BEs();
                        if (iBF1 > 0 && iBEs > 0) {
                            filterManagerImpl.setFilterChainOutputSize(iKeyAt, iBF1, iBEs);
                        }
                    }
                } else if (!C24750yX.areEqual(filterModelAor.getFilterName(), "filter_chain") && !C24750yX.areEqual(filterModelAor.getFilterName(), AbstractC44809L6o.A00(422))) {
                    TransformMatrixParams transformMatrixParams4 = filterModelAor.getTransformMatrixParams();
                    boolean z3 = transformMatrixParams.A0E;
                    transformMatrixParams4.A03 = z3 ? 1.0f : transformMatrixParams.A03;
                    transformMatrixParams4.A02 = z3 ? 0.0f : transformMatrixParams.A02;
                    transformMatrixParams4.A04 = z3 ? 0.0f : transformMatrixParams.A04;
                    transformMatrixParams4.A05 = z3 ? 0.0f : transformMatrixParams.A05;
                    transformMatrixParams4.A01 = z3 ? 0.0f : transformMatrixParams.A01;
                    transformMatrixParams4.A0F = transformMatrixParams.A0F;
                    transformMatrixParams4.A0G = transformMatrixParams.A0G;
                    z2 = false;
                }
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
        int i = this.A01.A06.A0A;
        if (i > 0) {
            return i;
        }
        SparseArray sparseArray = this.A00;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            InterfaceC55982Rti interfaceC55982Rti = (InterfaceC55982Rti) sparseArray.get(sparseArray.keyAt(i2));
            if (interfaceC55982Rti != null) {
                return interfaceC55982Rti.BEs();
            }
        }
        return i;
    }

    @Override // p000X.InterfaceC55982Rti
    public int BF1() {
        int i = this.A01.A06.A0B;
        if (i > 0) {
            return i;
        }
        SparseArray sparseArray = this.A00;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            InterfaceC55982Rti interfaceC55982Rti = (InterfaceC55982Rti) sparseArray.get(sparseArray.keyAt(i2));
            if (interfaceC55982Rti != null) {
                return interfaceC55982Rti.BF1();
            }
        }
        return i;
    }

    @Override // p000X.InterfaceC55982Rti
    public float getAspectRatio() {
        TransformMatrixParams transformMatrixParams = this.A01.A06;
        float f = transformMatrixParams.A0E ? 0.0f : transformMatrixParams.A01;
        if (f > 0.0f) {
            return f;
        }
        float f2 = transformMatrixParams.A00;
        if (f2 > 0.0f) {
            return f2;
        }
        SparseArray sparseArray = this.A00;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            InterfaceC55982Rti interfaceC55982Rti = (InterfaceC55982Rti) sparseArray.get(sparseArray.keyAt(i));
            if (interfaceC55982Rti != null) {
                return interfaceC55982Rti.getAspectRatio();
            }
        }
        return f2;
    }
}
