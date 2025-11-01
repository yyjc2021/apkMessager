package p000X;

import com.facebook.cameracore.ardelivery.model.ModelPathsHolder;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public final class A2S {
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC50530OXb A03;
    public C53710QYr A04;
    public C9YP A05;
    public Boolean A06;
    public Integer A07;
    public Integer A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public String A0S;
    public String A0T;
    public String A0U;
    public String A0V;
    public String A0W;
    public String A0X;
    public String A0Y;
    public String A0Z;
    public String A0a;
    public String A0b;
    public HashMap A0c;
    public List A0d;
    public Map A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;

    @Deprecated
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;

    public A2S(C209529xi c209529xi) {
        this.A0g = false;
        this.A06 = null;
        this.A0m = true;
        this.A0N = ConstantsKt.CAMERA_ID_FRONT;
        this.A0O = ConstantsKt.CAMERA_ID_FRONT;
        this.A0P = null;
        this.A0Q = ConstantsKt.CAMERA_ID_FRONT;
        this.A05 = C9YP.NONE;
        this.A0h = true;
        this.A0B = c209529xi.A0D;
        this.A0C = c209529xi.A0E;
        this.A0c = c209529xi.A0d;
        this.A07 = c209529xi.A09;
        this.A08 = c209529xi.A0A;
        this.A0J = c209529xi.A0K;
        this.A0K = c209529xi.A0L;
        this.A0V = c209529xi.A0W;
        this.A0W = c209529xi.A0X;
        this.A0S = c209529xi.A0T;
        this.A0T = c209529xi.A0U;
        this.A0U = c209529xi.A0V;
        this.A0k = c209529xi.A0k;
        this.A0e = c209529xi.A0f;
        this.A0n = c209529xi.A0n;
        this.A0j = c209529xi.A0j;
        this.A0a = c209529xi.A0b;
        this.A0b = c209529xi.A0c;
        this.A0Y = c209529xi.A0Z;
        this.A0Z = c209529xi.A0a;
        this.A0E = c209529xi.A0F;
        this.A02 = c209529xi.A05;
        this.A01 = c209529xi.A04;
        this.A00 = c209529xi.A03;
        this.A0f = c209529xi.A0g;
        this.A0g = c209529xi.A0h;
        this.A06 = c209529xi.A08;
        this.A0N = c209529xi.A0O;
        this.A0O = c209529xi.A0P;
        this.A0P = c209529xi.A0Q;
        this.A0Q = c209529xi.A0R;
        this.A0R = c209529xi.A0S;
        this.A0i = c209529xi.A0i;
        this.A09 = c209529xi.A0B;
        this.A0A = c209529xi.A0C;
        this.A05 = c209529xi.A00;
        this.A04 = c209529xi.A07;
        this.A0L = c209529xi.A0M;
        this.A0M = c209529xi.A0N;
        this.A0I = c209529xi.A0J;
        this.A0X = c209529xi.A0Y;
        this.A0G = c209529xi.A0H;
        this.A0H = c209529xi.A0I;
        this.A0d = c209529xi.A0e;
        this.A03 = c209529xi.A06;
        this.A0h = c209529xi.A02;
        this.A0D = c209529xi.A01;
        this.A0F = c209529xi.A0G;
        this.A0l = c209529xi.A0l;
    }

    public void A00(ModelPathsHolder modelPathsHolder) {
        HashMap map;
        if (modelPathsHolder == null) {
            map = AnonymousClass001.A0w();
        } else {
            String modelPath = modelPathsHolder.getModelPath(C9ZA.A0E);
            String modelPath2 = modelPathsHolder.getModelPath(C9ZA.A0A);
            String modelPath3 = modelPathsHolder.getModelPath(C9ZA.A0C);
            String modelPath4 = modelPathsHolder.getModelPath(C9ZA.A0G);
            HashMap mapA0w = AnonymousClass001.A0w();
            String[] strArr = AbstractC204589nM.A00;
            mapA0w.put(strArr[0], modelPath);
            mapA0w.put(strArr[1], modelPath2);
            mapA0w.put(strArr[2], modelPath3);
            mapA0w.put(strArr[3], modelPath4);
            map = new HashMap(mapA0w);
        }
        this.A0c = map;
    }

    public void A01(ModelPathsHolder modelPathsHolder) {
        if (modelPathsHolder != null) {
            this.A0G = modelPathsHolder.getModelPath(C9ZA.A0e);
        }
    }

    public void A02(ModelPathsHolder modelPathsHolder) {
        if (modelPathsHolder != null) {
            this.A0I = modelPathsHolder.getModelPath(C9ZA.A08);
        }
    }

    public void A03(ModelPathsHolder modelPathsHolder) {
        if (modelPathsHolder != null) {
            this.A0J = modelPathsHolder.getModelPath(C9ZA.A02);
            this.A0K = modelPathsHolder.getModelPath(C9ZA.A03);
            this.A0k = false;
        }
    }

    public void A04(ModelPathsHolder modelPathsHolder) {
        if (modelPathsHolder != null) {
            this.A0V = modelPathsHolder.getModelPath(C9ZA.A02);
            this.A0W = modelPathsHolder.getModelPath(C9ZA.A03);
            this.A0U = modelPathsHolder.getModelPath(C9ZA.A04);
            C9ZA c9za = C9ZA.A0V;
            if (modelPathsHolder.mModelPaths.containsKey(c9za)) {
                this.A0S = modelPathsHolder.getModelPath(c9za);
            }
            C9ZA c9za2 = C9ZA.A0W;
            if (modelPathsHolder.mModelPaths.containsKey(c9za2)) {
                this.A0T = modelPathsHolder.getModelPath(c9za2);
            }
            this.A0k = false;
        }
    }

    public void A05(String str) {
        if (str == null || str.isEmpty()) {
            str = ConstantsKt.CAMERA_ID_FRONT;
        }
        this.A0O = str;
    }

    public void A06(String str) {
        if (str == null || str.isEmpty()) {
            str = ConstantsKt.CAMERA_ID_FRONT;
        }
        this.A0Q = str;
    }

    public A2S() {
        this.A0g = false;
        this.A06 = null;
        this.A0m = true;
        this.A0N = ConstantsKt.CAMERA_ID_FRONT;
        this.A0O = ConstantsKt.CAMERA_ID_FRONT;
        this.A0P = null;
        this.A0Q = ConstantsKt.CAMERA_ID_FRONT;
        this.A05 = C9YP.NONE;
        this.A0h = true;
    }
}
