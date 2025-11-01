package p000X;

import java.lang.reflect.Field;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qgy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53833Qgy {
    public static final C54712RJs A00;
    public static final Field[] A01;

    static {
        C54712RJs c54712RJs = new C54712RJs();
        A00 = c54712RJs;
        A01 = new Field[]{C54712RJs.A00(c54712RJs, c54712RJs.lowerEndpoint), C54712RJs.A00(c54712RJs, c54712RJs.upperEndpoint), C54712RJs.A00(c54712RJs, c54712RJs.lowerBoundType), C54712RJs.A00(c54712RJs, c54712RJs.upperBoundType)};
    }

    public static C54712RJs A00(C72653Vp c72653Vp, AbstractC63372to abstractC63372to) {
        if (c72653Vp == null) {
            return A00;
        }
        new RDF().A00 = abstractC63372to._base._typeFactory;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Field[] fieldArr = A01;
        Field field = fieldArr[0];
        field.getClass();
        String name = field.getName();
        Field field2 = fieldArr[1];
        field2.getClass();
        String name2 = field2.getName();
        Field field3 = fieldArr[2];
        field3.getClass();
        String name3 = field3.getName();
        Field field4 = fieldArr[3];
        field4.getClass();
        String name4 = field4.getName();
        C54712RJs c54712RJs = new C54712RJs();
        c54712RJs.lowerEndpoint = name;
        c54712RJs.upperEndpoint = name2;
        c54712RJs.lowerBoundType = name3;
        c54712RJs.upperBoundType = name4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54712RJs;
    }
}
