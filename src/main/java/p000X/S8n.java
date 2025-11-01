package p000X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeConverter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S8n extends AbstractC59561TsQ {
    public Matrix A00 = AbstractC36435HSq.A0T();
    public static final String[] A03 = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};
    public static final Property A01 = new C56316S0k(5);
    public static final Property A02 = new C56316S0k(6);

    public static void A00(TN1 tn1) {
        View view = tn1.A00;
        if (view.getVisibility() != 8) {
            Map map = tn1.A02;
            map.put("android:changeTransform:parent", view.getParent());
            C57326SlP c57326SlP = new C57326SlP();
            c57326SlP.A05 = view.getTranslationX();
            c57326SlP.A06 = view.getTranslationY();
            c57326SlP.A07 = view.getTranslationZ();
            c57326SlP.A03 = view.getScaleX();
            c57326SlP.A04 = view.getScaleY();
            c57326SlP.A00 = view.getRotationX();
            c57326SlP.A01 = view.getRotationY();
            c57326SlP.A02 = view.getRotation();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put("android:changeTransform:transforms", c57326SlP);
            Matrix matrix = view.getMatrix();
            map.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
            Matrix matrixA0T = AbstractC36435HSq.A0T();
            T9E.A02.A02(matrixA0T, (View) view.getParent());
            matrixA0T.preTranslate(-r2.getScrollX(), -r2.getScrollY());
            map.put("android:changeTransform:parentMatrix", matrixA0T);
            map.put("android:changeTransform:intermediateMatrix", view.getTag(R.id._name_removed__res_0x7f0b1786));
            map.put("android:changeTransform:intermediateParentMatrix", view.getTag(R.id._name_removed__res_0x7f0b1096));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:252:0x02de, code lost:
    
        r1 = r9 - 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:303:? A[RETURN, SYNTHETIC] */
    @Override // p000X.AbstractC59561TsQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Animator A0A(ViewGroup viewGroup, TN1 tn1, TN1 tn12) throws NoSuchMethodException, SecurityException {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder;
        int i;
        C56364S3i c56364S3i;
        C56367S3l c56367S3l;
        C56364S3i c56364S3i2;
        U9K u9k;
        TN1 tn1A0E;
        if (tn1 != null && tn12 != null) {
            Map map = tn1.A02;
            if (map.containsKey("android:changeTransform:parent")) {
                Map map2 = tn12.A02;
                if (map2.containsKey("android:changeTransform:parent")) {
                    View view = (View) map.get("android:changeTransform:parent");
                    View view2 = (View) map2.get("android:changeTransform:parent");
                    boolean z = !(A0k(view) && A0k(view2)) ? view == view2 : !((tn1A0E = A0E(view, true)) == null || view2 != tn1A0E.A00);
                    Object obj = map.get("android:changeTransform:intermediateMatrix");
                    if (obj != null) {
                        map.put("android:changeTransform:matrix", obj);
                    }
                    Object obj2 = map.get("android:changeTransform:intermediateParentMatrix");
                    if (obj2 != null) {
                        map.put("android:changeTransform:parentMatrix", obj2);
                    }
                    if (z) {
                        Matrix matrix = (Matrix) map2.get("android:changeTransform:parentMatrix");
                        tn12.A00.setTag(R.id._name_removed__res_0x7f0b1096, matrix);
                        Matrix matrix2 = this.A00;
                        matrix2.reset();
                        matrix.invert(matrix2);
                        Matrix matrixA0T = (Matrix) map.get("android:changeTransform:matrix");
                        if (matrixA0T == null) {
                            matrixA0T = AbstractC36435HSq.A0T();
                            map.put("android:changeTransform:matrix", matrixA0T);
                        }
                        matrixA0T.postConcat((Matrix) map.get("android:changeTransform:parentMatrix"));
                        matrixA0T.postConcat(matrix2);
                    }
                    Matrix matrix3 = (Matrix) map.get("android:changeTransform:matrix");
                    Matrix matrix4 = (Matrix) map2.get("android:changeTransform:matrix");
                    if (matrix3 == null) {
                        matrix3 = JIB.A00;
                    }
                    if (matrix4 == null) {
                        matrix4 = JIB.A00;
                    }
                    if (matrix3.equals(matrix4)) {
                        objectAnimatorOfPropertyValuesHolder = null;
                    } else {
                        C57326SlP c57326SlP = (C57326SlP) map2.get("android:changeTransform:transforms");
                        View view3 = tn12.A00;
                        view3.setTranslationX(0.0f);
                        view3.setTranslationY(0.0f);
                        view3.setTranslationZ(0.0f);
                        view3.setScaleX(1.0f);
                        view3.setScaleY(1.0f);
                        view3.setRotationX(0.0f);
                        view3.setRotationY(0.0f);
                        view3.setRotation(0.0f);
                        float[] fArr = new float[9];
                        matrix3.getValues(fArr);
                        float[] fArr2 = new float[9];
                        matrix4.getValues(fArr2);
                        TDB tdb = new TDB(view3, fArr);
                        Property property = A01;
                        TWO two = new TWO();
                        two.A00 = new float[9];
                        PropertyValuesHolder propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(property, two, fArr, fArr2);
                        float f = fArr[2];
                        float f2 = fArr[5];
                        float f3 = fArr2[2];
                        float f4 = fArr2[5];
                        Path pathA0W = AbstractC36435HSq.A0W();
                        pathA0W.moveTo(f, f2);
                        pathA0W.lineTo(f3, f4);
                        objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(tdb, propertyValuesHolderOfObject, PropertyValuesHolder.ofObject(A02, (TypeConverter) null, pathA0W));
                        S2I s2i = new S2I();
                        s2i.A01 = AbstractC36435HSq.A0T();
                        s2i.A05 = z;
                        s2i.A06 = true;
                        s2i.A02 = view3;
                        s2i.A04 = c57326SlP;
                        s2i.A03 = tdb;
                        s2i.A00 = matrix4;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        objectAnimatorOfPropertyValuesHolder.addListener(s2i);
                        objectAnimatorOfPropertyValuesHolder.addPauseListener(s2i);
                    }
                    if (!z || objectAnimatorOfPropertyValuesHolder == null) {
                        return objectAnimatorOfPropertyValuesHolder;
                    }
                    View view4 = tn12.A00;
                    Matrix matrix5 = new Matrix((Matrix) map2.get("android:changeTransform:parentMatrix"));
                    AbstractC57338Slc abstractC57338Slc = T9E.A02;
                    abstractC57338Slc.A03(matrix5, viewGroup);
                    if (Build.VERSION.SDK_INT == 28) {
                        if (!C58772TcQ.A04) {
                            try {
                                if (!C58772TcQ.A05) {
                                    try {
                                        C58772TcQ.A01 = Class.forName("android.view.GhostView");
                                    } catch (ClassNotFoundException unused) {
                                    }
                                    C58772TcQ.A05 = true;
                                }
                                Method declaredMethod = C58772TcQ.A01.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
                                C58772TcQ.A02 = declaredMethod;
                                declaredMethod.setAccessible(true);
                            } catch (NoSuchMethodException unused2) {
                            }
                            C58772TcQ.A04 = true;
                        }
                        Method method = C58772TcQ.A02;
                        u9k = null;
                        if (method != null) {
                            try {
                                View view5 = (View) method.invoke(null, view4, viewGroup, matrix5);
                                C58772TcQ c58772TcQ = new C58772TcQ();
                                c58772TcQ.A00 = view5;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c56364S3i2 = c58772TcQ;
                            } catch (IllegalAccessException unused3) {
                            } catch (InvocationTargetException e) {
                                throw new RuntimeException(e.getCause());
                            }
                        }
                        if (u9k != null) {
                            return objectAnimatorOfPropertyValuesHolder;
                        }
                        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeTransform:parent");
                        View view6 = tn1.A00;
                        u9k.Cro(view6, viewGroup2);
                        AbstractC59561TsQ abstractC59561TsQ = this;
                        while (abstractC59561TsQ.A0B != null) {
                            abstractC59561TsQ = abstractC59561TsQ.A0B;
                        }
                        S8r s8r = new S8r();
                        s8r.A00 = view4;
                        s8r.A01 = u9k;
                        abstractC59561TsQ.A0c(s8r);
                        if (view6 != view4) {
                            abstractC57338Slc.A04(view6, 0.0f);
                        }
                        abstractC57338Slc.A04(view4, 1.0f);
                        return objectAnimatorOfPropertyValuesHolder;
                    }
                    if (!(view4.getParent() instanceof ViewGroup)) {
                        throw AnonymousClass001.A0L("Ghosted views must be parented by a ViewGroup");
                    }
                    C56367S3l c56367S3l2 = (C56367S3l) viewGroup.getTag(R.id._name_removed__res_0x7f0b095d);
                    C56364S3i c56364S3i3 = (C56364S3i) view4.getTag(R.id._name_removed__res_0x7f0b095c);
                    if (c56364S3i3 != null) {
                        ViewGroup viewGroup3 = (ViewGroup) c56364S3i3.getParent();
                        if (viewGroup3 != c56367S3l2) {
                            i = c56364S3i3.A00;
                            viewGroup3.removeView(c56364S3i3);
                        } else {
                            c56364S3i3.A01 = matrix5;
                            c56364S3i = c56364S3i3;
                            c56364S3i.A00++;
                            c56364S3i2 = c56364S3i;
                        }
                    } else {
                        i = 0;
                    }
                    C56364S3i c56364S3i4 = new C56364S3i(view4.getContext());
                    c56364S3i4.A05 = new TY2(c56364S3i4, 0);
                    c56364S3i4.A03 = view4;
                    c56364S3i4.setWillNotDraw(false);
                    c56364S3i4.setClipChildren(false);
                    c56364S3i4.setLayerType(2, null);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c56364S3i4.A01 = matrix5;
                    if (c56367S3l2 == null) {
                        C56367S3l c56367S3l3 = new C56367S3l(viewGroup.getContext());
                        c56367S3l3.setClipChildren(false);
                        c56367S3l3.A00 = viewGroup;
                        viewGroup.setTag(R.id._name_removed__res_0x7f0b095d, c56367S3l3);
                        c56367S3l3.A00.getOverlay().add(c56367S3l3);
                        c56367S3l3.A01 = true;
                        c56367S3l = c56367S3l3;
                    } else {
                        if (!c56367S3l2.A01) {
                            throw AnonymousClass001.A0P("This GhostViewHolder is detached!");
                        }
                        ViewGroup viewGroup4 = c56367S3l2.A00;
                        viewGroup4.getOverlay().remove(c56367S3l2);
                        viewGroup4.getOverlay().add(c56367S3l2);
                        c56367S3l = c56367S3l2;
                    }
                    C56364S3i.A00(viewGroup, c56367S3l);
                    C56364S3i.A00(viewGroup, c56364S3i4);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C56367S3l.A00(c56364S3i4.A03, arrayListA0t);
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    int childCount = c56367S3l.getChildCount() - 1;
                    int i2 = 0;
                    while (i2 <= childCount) {
                        int i3 = (i2 + childCount) / 2;
                        C56367S3l.A00(((C56364S3i) c56367S3l.getChildAt(i3)).A03, arrayListA0t2);
                        if (arrayListA0t.isEmpty() || arrayListA0t2.isEmpty() || arrayListA0t.get(0) != arrayListA0t2.get(0)) {
                            i2 = i3 + 1;
                        } else {
                            int iMin = Math.min(arrayListA0t.size(), arrayListA0t2.size());
                            int i4 = 1;
                            while (true) {
                                if (i4 >= iMin) {
                                    if (arrayListA0t2.size() == iMin) {
                                        break;
                                    }
                                } else {
                                    View view7 = (View) arrayListA0t.get(i4);
                                    View view8 = (View) arrayListA0t2.get(i4);
                                    if (view7 != view8) {
                                        ViewGroup viewGroup5 = (ViewGroup) view7.getParent();
                                        int childCount2 = viewGroup5.getChildCount();
                                        if (view7.getZ() == view8.getZ()) {
                                            for (int i5 = 0; i5 < childCount2; i5++) {
                                                View childAt = viewGroup5.getChildAt(TKX.A00(viewGroup5, i5));
                                                if (childAt != view7) {
                                                    if (childAt == view8) {
                                                        break;
                                                    }
                                                }
                                            }
                                        } else if (view7.getZ() > view8.getZ()) {
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            i2 = i3 + 1;
                        }
                        arrayListA0t2.clear();
                    }
                    if (i2 < 0 || i2 >= c56367S3l.getChildCount()) {
                        c56367S3l.addView(c56364S3i4);
                    } else {
                        c56367S3l.addView(c56364S3i4, i2);
                    }
                    c56364S3i4.A00 = i;
                    c56364S3i = c56364S3i4;
                    c56364S3i.A00++;
                    c56364S3i2 = c56364S3i;
                    u9k = c56364S3i2;
                    if (u9k != null) {
                    }
                }
            }
        }
        return null;
    }
}
