package p000X;

import android.opengl.Matrix;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterManagerImpl;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.TypedParameterMap;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.transformmatrix.model.TransformMatrixParams;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.R2o, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public class C54364R2o implements InterfaceC55982Rti {
    public final ValueMapFilterModel A00;
    public final InterfaceC55631Rlt A01;
    public final ConcurrentHashMap A02;
    public final float[] A03;
    public final InterfaceC55630Rls A04;
    public final float[] A05;
    public final float[] A06;

    public C54364R2o(ValueMapFilterModel valueMapFilterModel, InterfaceC55630Rls interfaceC55630Rls, InterfaceC55631Rlt interfaceC55631Rlt) {
        C18P.A1I(valueMapFilterModel, interfaceC55630Rls);
        this.A00 = valueMapFilterModel;
        this.A04 = interfaceC55630Rls;
        this.A01 = interfaceC55631Rlt;
        this.A06 = new float[16];
        this.A03 = new float[16];
        this.A05 = new float[16];
        this.A02 = AbstractC50863Ofy.A15();
    }

    public FilterManagerImpl A00(FilterManagerImpl filterManagerImpl, String str) {
        if (this instanceof C51677OxW) {
            boolean zA0Q = C24750yX.A0Q(0, filterManagerImpl, str);
            if (str.equals("left_filter")) {
                return filterManagerImpl.getSubFilterManager(0);
            }
            if (str.equals("right_filter")) {
                return filterManagerImpl.getSubFilterManager(zA0Q ? 1 : 0);
            }
            throw AbstractC10760Rg.A06("Invalid ValueMapFilterModel identifier: ", str);
        }
        C24750yX.A0I(filterManagerImpl, str);
        FilterManagerImpl filterManagerImpl2 = (FilterManagerImpl) filterManagerImpl.mNamedSubFilterMangerMap.get(str);
        if (filterManagerImpl2 != null) {
            return filterManagerImpl2;
        }
        FilterManagerImpl filterManagerImpl3 = new FilterManagerImpl(filterManagerImpl.mTextureLoader, filterManagerImpl.mExternalRenderDelegate, filterManagerImpl.mForceGlslEs3);
        filterManagerImpl.mNamedSubFilterMangerMap.put(str, filterManagerImpl3);
        return filterManagerImpl3;
    }

    public void A01(FilterManagerImpl filterManagerImpl, String str) {
        if (!(this instanceof C51677OxW)) {
            C24750yX.A0I(filterManagerImpl, str);
            filterManagerImpl.syncFilterInput(str);
            return;
        }
        boolean zA0Q = C24750yX.A0Q(0, filterManagerImpl, str);
        if (str.equals("left_filter")) {
            filterManagerImpl.syncSplitScreenFilterPosition(0);
        } else if (str.equals("right_filter")) {
            filterManagerImpl.syncSplitScreenFilterPosition(zA0Q ? 1 : 0);
        }
    }

    @Override // p000X.InterfaceC55982Rti
    public void A96(FilterManagerImpl filterManagerImpl) {
        boolean z = this instanceof C51677OxW;
        if (z) {
            ValueMapFilterModel valueMapFilterModel = this.A00;
            String filterName = valueMapFilterModel.getFilterName();
            if (!C24750yX.areEqual(filterName, "split_screen")) {
                throw AbstractC10760Rg.A06("Invalid ValueMapFilterModel identifier: ", filterName);
            }
            if (filterManagerImpl.mCachedModel != valueMapFilterModel) {
                filterManagerImpl.mCachedModel = valueMapFilterModel;
                filterManagerImpl.createSplitScreenFilter();
            }
            TypedParameterMap typedParameterMapA00 = valueMapFilterModel.A00();
            Object obj = typedParameterMapA00.A02.get("left_filter");
            Object obj2 = typedParameterMapA00.A02.get("right_filter");
            if (obj == null && obj2 == null) {
                throw AnonymousClass001.A0T("Invalid ValueMapFilterModel configuration: SplitScreenFilter requires at least one filter");
            }
        } else {
            ValueMapFilterModel valueMapFilterModel2 = this.A00;
            if (filterManagerImpl.mCachedModel != valueMapFilterModel2) {
                filterManagerImpl.mCachedModel = valueMapFilterModel2;
                String filterName2 = valueMapFilterModel2.getFilterName();
                if (!C24750yX.areEqual(filterName2, "split_screen")) {
                    InterfaceC55630Rls interfaceC55630Rls = this.A04;
                    try {
                        filterManagerImpl.createFilter(interfaceC55630Rls.createFilterFactory(filterName2));
                    } catch (RuntimeException e) {
                        C18960nH.A0E("ValueMapFilterUpdater", AbstractC10760Rg.A1C("applyFilter: createFilter failed, defaulting to NORMAL filter. Exception: ", e));
                        filterManagerImpl.createFilter(interfaceC55630Rls.createFilterFactory("normal"));
                    }
                }
            }
        }
        ConcurrentHashMap concurrentHashMap = this.A02;
        TypedParameterMap typedParameterMapA002 = this.A00.A00();
        Iterator itA10 = AnonymousClass001.A10(concurrentHashMap);
        while (itA10.hasNext()) {
            String strA0v = AbstractC22356AkH.A0v(AbstractC50864Ofz.A0x(itA10));
            if (typedParameterMapA002.A02.get(strA0v) == null) {
                if (!z) {
                    filterManagerImpl.unsetFilterInput(strA0v);
                } else if (strA0v.equals("left_filter")) {
                    filterManagerImpl.unsetSplitScreenFilterPosition(0);
                } else if (strA0v.equals("right_filter")) {
                    filterManagerImpl.unsetSplitScreenFilterPosition(1);
                }
                concurrentHashMap.remove(strA0v);
            }
        }
        if (!typedParameterMapA002.A02.isEmpty()) {
            C29972E3n c29972E3n = new C29972E3n(12, concurrentHashMap, filterManagerImpl, this);
            Iterator itA102 = AnonymousClass001.A10(typedParameterMapA002.A02);
            while (itA102.hasNext()) {
                c29972E3n.invoke(itA102.next());
            }
        }
    }

    @Override // p000X.InterfaceC55982Rti
    public void A9B(FilterManagerImpl filterManagerImpl, InterfaceC55858RrB interfaceC55858RrB, Long l) {
        TypedParameterMap typedParameterMapA00 = this.A00.A00();
        if (!typedParameterMapA00.A05.isEmpty()) {
            C22419AlJ c22419AlJ = new C22419AlJ(1, this, l, filterManagerImpl, interfaceC55858RrB, typedParameterMapA00);
            Iterator itA10 = AnonymousClass001.A10(typedParameterMapA00.A05);
            while (itA10.hasNext()) {
                c22419AlJ.invoke(itA10.next());
            }
        }
        ConcurrentHashMap concurrentHashMap = this.A02;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        Iterator itA102 = AnonymousClass001.A10(concurrentHashMap);
        while (itA102.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA102);
            ((InterfaceC55982Rti) entryA13.getValue()).A9B(A00(filterManagerImpl, AnonymousClass001.A0j(entryA13)), interfaceC55858RrB, l);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b A[ORIG_RETURN, RETURN] */
    @Override // p000X.InterfaceC55982Rti
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A9J(FilterManagerImpl filterManagerImpl, float[] fArr, float[] fArr2) {
        float[] textureTransform;
        int iIntValue;
        float[] contentTransform;
        boolean zA0Q = C24750yX.A0Q(0, filterManagerImpl, fArr);
        C24750yX.A0G(fArr2, 2);
        ValueMapFilterModel valueMapFilterModel = this.A00;
        TransformMatrixParams transformMatrixParams = valueMapFilterModel.getTransformMatrixParams();
        int iIntValue2 = transformMatrixParams.A0D.intValue();
        if (iIntValue2 != zA0Q) {
            if (iIntValue2 != 2) {
                if (iIntValue2 == 3) {
                    textureTransform = this.A03;
                    Matrix.multiplyMM(textureTransform, 0, fArr, 0, valueMapFilterModel.getTextureTransform(), 0);
                }
                iIntValue = transformMatrixParams.A0C.intValue();
                if (iIntValue != zA0Q) {
                    if (iIntValue != 2) {
                        if (iIntValue == 3) {
                            contentTransform = this.A05;
                            Matrix.multiplyMM(contentTransform, 0, fArr2, 0, valueMapFilterModel.getContentTransform(), 0);
                        }
                        if (this instanceof C51677OxW) {
                            return;
                        }
                        Iterator itA10 = AnonymousClass001.A10(this.A02);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            ((InterfaceC55982Rti) entryA13.getValue()).A9J(A00(filterManagerImpl, AnonymousClass001.A0j(entryA13)), fArr, fArr2);
                        }
                        return;
                    }
                    contentTransform = valueMapFilterModel.getContentTransform();
                    if (contentTransform != null) {
                    }
                    if (this instanceof C51677OxW) {
                    }
                } else {
                    contentTransform = fArr2;
                }
                filterManagerImpl.setFloatArrayParameter("content_transform", contentTransform);
                if (this instanceof C51677OxW) {
                }
            } else {
                textureTransform = valueMapFilterModel.getTextureTransform();
            }
            if (textureTransform != null) {
            }
            iIntValue = transformMatrixParams.A0C.intValue();
            if (iIntValue != zA0Q) {
            }
            filterManagerImpl.setFloatArrayParameter("content_transform", contentTransform);
            if (this instanceof C51677OxW) {
            }
        } else {
            textureTransform = fArr;
        }
        filterManagerImpl.setFloatArrayParameter("texture_transform", textureTransform);
        iIntValue = transformMatrixParams.A0C.intValue();
        if (iIntValue != zA0Q) {
        }
        filterManagerImpl.setFloatArrayParameter("content_transform", contentTransform);
        if (this instanceof C51677OxW) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a3  */
    @Override // p000X.InterfaceC55982Rti
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A9K(FilterManagerImpl filterManagerImpl, float f, int i, int i2) {
        float[] textureTransform;
        ValueMapFilterModel valueMapFilterModel = this.A00;
        TransformMatrixParams transformMatrixParams = valueMapFilterModel.getTransformMatrixParams();
        float f2 = transformMatrixParams.A00;
        if (f2 > 0.0f) {
            float[] fArr = this.A06;
            Matrix.setIdentityM(fArr, 0);
            Matrix.scaleM(fArr, 0, 1.0f, f2, 1.0f);
            Matrix.rotateM(fArr, 0, transformMatrixParams.A0E ? 0.0f : transformMatrixParams.A02, 0.0f, 0.0f, 1.0f);
            float f3 = transformMatrixParams.A0E ? 1.0f : transformMatrixParams.A03;
            Matrix.scaleM(fArr, 0, f3, f3, f3);
            boolean z = transformMatrixParams.A0E;
            Matrix.translateM(fArr, 0, (z ? 0.0f : transformMatrixParams.A04) / 2.0f, (z ? 0.0f : transformMatrixParams.A05) / 2.0f, 0.0f);
            boolean z2 = transformMatrixParams.A0F;
            if (z2 || transformMatrixParams.A0G) {
                Matrix.scaleM(fArr, 0, z2 ? -1.0f : 1.0f, transformMatrixParams.A0G ? -1.0f : 1.0f, 1.0f);
            }
            if (!transformMatrixParams.A0E) {
                float f4 = transformMatrixParams.A01;
                float f5 = f4 > 0.0f ? 1.0f / f4 : 1.0f / f2;
                Matrix.scaleM(fArr, 0, 1.0f, f5, 1.0f);
                textureTransform = this.A03;
                Matrix.multiplyMM(textureTransform, 0, valueMapFilterModel.getTextureTransform(), 0, fArr, 0);
            }
        } else {
            textureTransform = valueMapFilterModel.getTextureTransform();
        }
        filterManagerImpl.setFloatArrayParameter("texture_transform", textureTransform);
        filterManagerImpl.setFloatArrayParameter("content_transform", valueMapFilterModel.getContentTransform());
        Iterator itA10 = AnonymousClass001.A10(this.A02);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            ((InterfaceC55982Rti) entryA13.getValue()).A9K(A00(filterManagerImpl, AnonymousClass001.A0j(entryA13)), f, i, i2);
        }
    }

    @Override // p000X.InterfaceC55982Rti
    public void A9L(FilterManagerImpl filterManagerImpl) {
        boolean z = this instanceof C51677OxW;
        C24750yX.A0G(filterManagerImpl, 0);
        ValueMapFilterModel valueMapFilterModel = this.A00;
        if (z) {
            Number numberA0j = AbstractC50863Ofy.A0j("split", valueMapFilterModel.A00().A04);
            if (numberA0j == null) {
                throw AnonymousClass001.A0O();
            }
            filterManagerImpl.setSplitScreenValue(numberA0j.floatValue());
            Iterator itA10 = AnonymousClass001.A10(this.A02);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                ((InterfaceC55982Rti) entryA13.getValue()).A9L(A00(filterManagerImpl, AnonymousClass001.A0j(entryA13)));
            }
            return;
        }
        TypedParameterMap typedParameterMapA00 = valueMapFilterModel.A00();
        if (!typedParameterMapA00.A04.isEmpty()) {
            C43993Koo c43993Koo = new C43993Koo(4, this, filterManagerImpl);
            Iterator itA102 = AnonymousClass001.A10(typedParameterMapA00.A04);
            while (itA102.hasNext()) {
                c43993Koo.invoke(itA102.next());
            }
        }
        if (!typedParameterMapA00.A03.isEmpty()) {
            C43993Koo c43993Koo2 = new C43993Koo(5, this, filterManagerImpl);
            Iterator itA103 = AnonymousClass001.A10(typedParameterMapA00.A03);
            while (itA103.hasNext()) {
                c43993Koo2.invoke(itA103.next());
            }
        }
        if (!typedParameterMapA00.A07.isEmpty()) {
            C43993Koo c43993Koo3 = new C43993Koo(6, this, filterManagerImpl);
            Iterator itA104 = AnonymousClass001.A10(typedParameterMapA00.A07);
            while (itA104.hasNext()) {
                c43993Koo3.invoke(itA104.next());
            }
        }
        if (!typedParameterMapA00.A06.isEmpty()) {
            C43993Koo c43993Koo4 = new C43993Koo(7, this, filterManagerImpl);
            Iterator itA105 = AnonymousClass001.A10(typedParameterMapA00.A06);
            while (itA105.hasNext()) {
                c43993Koo4.invoke(itA105.next());
            }
        }
        if (!typedParameterMapA00.A00.isEmpty()) {
            C43993Koo c43993Koo5 = new C43993Koo(8, this, filterManagerImpl);
            Iterator itA106 = AnonymousClass001.A10(typedParameterMapA00.A00);
            while (itA106.hasNext()) {
                c43993Koo5.invoke(itA106.next());
            }
        }
        if (!typedParameterMapA00.A08.isEmpty()) {
            C43993Koo c43993Koo6 = new C43993Koo(9, this, filterManagerImpl);
            Iterator itA107 = AnonymousClass001.A10(typedParameterMapA00.A08);
            while (itA107.hasNext()) {
                c43993Koo6.invoke(itA107.next());
            }
        }
        if (!typedParameterMapA00.A09.isEmpty()) {
            C43993Koo c43993Koo7 = new C43993Koo(10, this, filterManagerImpl);
            Iterator itA108 = AnonymousClass001.A10(typedParameterMapA00.A09);
            while (itA108.hasNext()) {
                c43993Koo7.invoke(itA108.next());
            }
        }
        if (!typedParameterMapA00.A01.isEmpty()) {
            C43993Koo c43993Koo8 = new C43993Koo(11, this, filterManagerImpl);
            Iterator itA109 = AnonymousClass001.A10(typedParameterMapA00.A01);
            while (itA109.hasNext()) {
                c43993Koo8.invoke(itA109.next());
            }
        }
        Iterator itA1010 = AnonymousClass001.A10(this.A02);
        while (itA1010.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA1010);
            ((InterfaceC55982Rti) entryA132.getValue()).A9L(A00(filterManagerImpl, AnonymousClass001.A0j(entryA132)));
        }
    }

    @Override // p000X.InterfaceC55982Rti
    public FilterModel Aor() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55982Rti
    public int BEs() {
        return this.A00.getTransformMatrixParams().A0A;
    }

    @Override // p000X.InterfaceC55982Rti
    public int BF1() {
        return this.A00.getTransformMatrixParams().A0B;
    }

    @Override // p000X.InterfaceC55982Rti
    public float getAspectRatio() {
        return this.A00.getTransformMatrixParams().A00;
    }
}
