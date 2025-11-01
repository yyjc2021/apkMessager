package p000X;

import com.facebook.fury.context.ReqContext;
import com.facebook.fury.props.ReadableProps;
import com.facebook.fury.props.ReqPropsProvider;
import com.facebook.fury.props.WritableProps;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.3Q7 */
/* loaded from: classes2.dex */
public final class C3Q7 implements ReqPropsProvider, C0Jt {
    public static final C3Q7 A00 = new C3Q7();
    public static final List A01;

    static {
        ArrayList arrayListA0u = AnonymousClass001.A0u(1);
        NLL nll = NLL.A02;
        C24750yX.A0C(nll);
        nll.A01 = 196608;
        arrayListA0u.add(nll);
        A01 = arrayListA0u;
    }

    @Override // p000X.C0Jt
    public C0w0 BKm() {
        return !(A01.isEmpty() ^ true) ? C0w0.NONE : C0w0.COARSE;
    }

    @Override // com.facebook.fury.props.ReqPropsProvider
    public boolean canEnhanceCurrentScope(ReqContext reqContext, int i, int i2) {
        C24750yX.A0G(reqContext, 0);
        List<NLL> list = A01;
        if (!list.isEmpty()) {
            for (NLL nll : list) {
                Optional optional = (Optional) nll.A00.get();
                Object object = reqContext.getObject(nll.A01, 1);
                if (object != null) {
                    if (!object.equals(optional)) {
                        return true;
                    }
                } else if (optional.isPresent()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.facebook.fury.props.ReqPropsProvider
    public void copyProps(ReadableProps readableProps, WritableProps writableProps) {
        C24750yX.A0I(readableProps, writableProps);
        List list = A01;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int i2 = ((NLL) list.get(i)).A01;
            writableProps.putObject(i2, readableProps.getObject(i2));
        }
    }

    @Override // com.facebook.fury.props.ReqPropsProvider
    public void fillReqChainProps(WritableProps writableProps, int i, int i2) {
    }

    @Override // com.facebook.fury.props.ReqPropsProvider
    public void fillReqContextProps(WritableProps writableProps, ReqContext reqContext, int i, int i2) {
        C24750yX.A0G(writableProps, 0);
        for (NLL nll : A01) {
            Optional optionalA00 = nll.A00(reqContext);
            if (optionalA00.isPresent()) {
                writableProps.putObject(nll.A01, optionalA00);
            }
        }
    }

    @Override // com.facebook.fury.props.ReqPropsProvider
    public boolean shouldFillReqChainProps(int i, int i2) {
        return false;
    }

    @Override // com.facebook.fury.props.ReqPropsProvider
    public boolean shouldFillReqContextProps(ReqContext reqContext, int i, int i2) {
        return !A01.isEmpty();
    }
}
