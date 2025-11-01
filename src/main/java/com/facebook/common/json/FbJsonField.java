package com.facebook.common.json;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC39481nm;
import p000X.AbstractC64452vz;
import p000X.AbstractC78133k5;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C37991kY;
import p000X.C4MV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public abstract class FbJsonField {
    public final Field A00;
    public final Method A01;

    public class BeanJsonField extends FbJsonField {
        @Override // com.facebook.common.json.FbJsonField
        public void deserialize(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
            try {
                Method method = this.A01;
                Object objA03 = AbstractC39481nm.A03(abstractC78133k5, c4mv, method != null ? method.getGenericParameterTypes()[0] : this.A00.getGenericType());
                if (objA03 != null) {
                    if (method != null) {
                        method.setAccessible(true);
                        method.invoke(obj, objA03);
                    } else {
                        Field field = this.A00;
                        field.setAccessible(true);
                        field.set(obj, objA03);
                    }
                }
            } catch (Exception e) {
                C18O.A1R(e);
                throw C0RU.createAndThrow();
            }
        }
    }

    public final class BoolJsonField extends FbJsonField {
        @Override // com.facebook.common.json.FbJsonField
        public void deserialize(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
            try {
                boolean zA1S = abstractC78133k5.A1S();
                Method method = this.A01;
                if (method != null) {
                    method.setAccessible(true);
                    method.invoke(obj, Boolean.valueOf(zA1S));
                } else {
                    Field field = this.A00;
                    field.setAccessible(true);
                    field.setBoolean(obj, zA1S);
                }
            } catch (Exception e) {
                C18O.A1R(e);
                throw C0RU.createAndThrow();
            }
        }
    }

    public final class DoubleJsonField extends FbJsonField {
        @Override // com.facebook.common.json.FbJsonField
        public void deserialize(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
            double dA12;
            try {
                EnumC39391nP enumC39391nPA19 = abstractC78133k5.A19();
                if (enumC39391nPA19 == EnumC39391nP.A09) {
                    abstractC78133k5.A2B();
                    dA12 = 0.0d;
                } else {
                    dA12 = (enumC39391nPA19 == EnumC39391nP.A0C && "NaN".equals(abstractC78133k5.A25())) ? Double.NaN : abstractC78133k5.A12();
                }
                Method method = this.A01;
                if (method != null) {
                    method.setAccessible(true);
                    method.invoke(obj, Double.valueOf(dA12));
                } else {
                    Field field = this.A00;
                    field.setAccessible(true);
                    field.setDouble(obj, dA12);
                }
            } catch (Exception e) {
                C18O.A1R(e);
                throw C0RU.createAndThrow();
            }
        }
    }

    public final class FloatJsonField extends FbJsonField {
        @Override // com.facebook.common.json.FbJsonField
        public void deserialize(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
            float fA1e;
            try {
                EnumC39391nP enumC39391nPA19 = abstractC78133k5.A19();
                if (enumC39391nPA19 == EnumC39391nP.A09) {
                    abstractC78133k5.A2B();
                    fA1e = 0.0f;
                } else {
                    fA1e = (enumC39391nPA19 == EnumC39391nP.A0C && "NaN".equals(abstractC78133k5.A25())) ? Float.NaN : abstractC78133k5.A1e();
                }
                Method method = this.A01;
                if (method != null) {
                    method.setAccessible(true);
                    method.invoke(obj, Float.valueOf(fA1e));
                } else {
                    Field field = this.A00;
                    field.setAccessible(true);
                    field.setFloat(obj, fA1e);
                }
            } catch (Exception e) {
                C18O.A1R(e);
                throw C0RU.createAndThrow();
            }
        }
    }

    public final class ImmutableListJsonField extends FbJsonField {
        public AbstractC64452vz A00;
        public Class A01;

        @Override // com.facebook.common.json.FbJsonField
        public void deserialize(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
            JsonDeserializer jsonDeserializerA0d;
            ImmutableListDeserializer immutableListDeserializer;
            ImmutableList immutableListM410of;
            try {
                Class cls = this.A01;
                AbstractC64452vz abstractC64452vz = this.A00;
                if (abstractC78133k5.A19() == EnumC39391nP.A09) {
                    immutableListM410of = ImmutableList.m410of();
                } else {
                    if (cls != null) {
                        immutableListDeserializer = new ImmutableListDeserializer();
                        immutableListDeserializer.A02 = cls;
                        jsonDeserializerA0d = null;
                        immutableListDeserializer.A00 = null;
                    } else {
                        if (abstractC64452vz == null) {
                            throw AnonymousClass001.A0L("Need to set simple or generic inner list type!");
                        }
                        jsonDeserializerA0d = ((C37991kY) abstractC78133k5.A1k()).A0d(c4mv, abstractC64452vz._type);
                        immutableListDeserializer = new ImmutableListDeserializer();
                        immutableListDeserializer.A02 = null;
                        immutableListDeserializer.A00 = null;
                    }
                    immutableListDeserializer.A01 = jsonDeserializerA0d;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    immutableListM410of = (ImmutableList) immutableListDeserializer.A0P(abstractC78133k5, c4mv);
                }
                Method method = super.A01;
                if (method != null) {
                    method.setAccessible(true);
                    method.invoke(obj, immutableListM410of);
                } else {
                    Field field = super.A00;
                    field.setAccessible(true);
                    field.set(obj, immutableListM410of);
                }
            } catch (Exception e) {
                C18O.A1R(e);
                throw C0RU.createAndThrow();
            }
        }
    }

    public final class IntJsonField extends FbJsonField {
        @Override // com.facebook.common.json.FbJsonField
        public void deserialize(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
            try {
                int iA1y = abstractC78133k5.A1y();
                Method method = this.A01;
                if (method != null) {
                    method.setAccessible(true);
                    method.invoke(obj, Integer.valueOf(iA1y));
                } else {
                    Field field = this.A00;
                    field.setAccessible(true);
                    field.setInt(obj, iA1y);
                }
            } catch (Exception e) {
                C18O.A1R(e);
                throw C0RU.createAndThrow();
            }
        }
    }

    public final class ListJsonField extends FbJsonField {
        public AbstractC64452vz A00;
        public Class A01;
        public JsonDeserializer A02;

        @Override // com.facebook.common.json.FbJsonField
        public void deserialize(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
            Object objA0t;
            JsonDeserializer jsonDeserializerA0d;
            ArrayListDeserializer arrayListDeserializer;
            try {
                if (abstractC78133k5.A19() == EnumC39391nP.A09) {
                    objA0t = AnonymousClass001.A0t();
                } else {
                    JsonDeserializer jsonDeserializer = this.A02;
                    JsonDeserializer jsonDeserializer2 = jsonDeserializer;
                    if (jsonDeserializer == null) {
                        Class cls = this.A01;
                        if (cls != null) {
                            ArrayListDeserializer arrayListDeserializer2 = new ArrayListDeserializer();
                            arrayListDeserializer2.A02 = cls;
                            jsonDeserializerA0d = null;
                            arrayListDeserializer2.A00 = null;
                            arrayListDeserializer = arrayListDeserializer2;
                        } else {
                            AbstractC64452vz abstractC64452vz = this.A00;
                            if (abstractC64452vz == null) {
                                throw AnonymousClass001.A0L("Need to set simple or generic inner list type!");
                            }
                            C37991kY c37991kY = (C37991kY) abstractC78133k5.A1k();
                            Preconditions.checkNotNull(c37991kY);
                            jsonDeserializerA0d = c37991kY.A0d(c4mv, abstractC64452vz._type);
                            ArrayListDeserializer arrayListDeserializer3 = new ArrayListDeserializer();
                            arrayListDeserializer3.A02 = null;
                            arrayListDeserializer3.A00 = null;
                            arrayListDeserializer = arrayListDeserializer3;
                        }
                        arrayListDeserializer.A01 = jsonDeserializerA0d;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A02 = arrayListDeserializer;
                        jsonDeserializer2 = arrayListDeserializer;
                    }
                    objA0t = (List) jsonDeserializer2.A0P(abstractC78133k5, c4mv);
                }
                Method method = super.A01;
                if (method != null) {
                    method.setAccessible(true);
                    method.invoke(obj, objA0t);
                } else {
                    Field field = super.A00;
                    field.setAccessible(true);
                    field.set(obj, objA0t);
                }
            } catch (Exception e) {
                C18O.A1R(e);
                throw C0RU.createAndThrow();
            }
        }
    }

    public final class LongJsonField extends FbJsonField {
        @Override // com.facebook.common.json.FbJsonField
        public void deserialize(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
            try {
                long jA16 = abstractC78133k5.A16();
                Method method = this.A01;
                if (method != null) {
                    method.setAccessible(true);
                    method.invoke(obj, Long.valueOf(jA16));
                } else {
                    Field field = this.A00;
                    field.setAccessible(true);
                    field.setLong(obj, jA16);
                }
            } catch (Exception e) {
                C18O.A1R(e);
                throw C0RU.createAndThrow();
            }
        }
    }

    public final class StringJsonField extends FbJsonField {
        @Override // com.facebook.common.json.FbJsonField
        public void deserialize(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
            try {
                String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                Method method = this.A01;
                if (method != null) {
                    method.setAccessible(true);
                    method.invoke(obj, strA04);
                } else {
                    Field field = this.A00;
                    field.setAccessible(true);
                    field.set(obj, strA04);
                }
            } catch (Exception e) {
                C18O.A1R(e);
                throw C0RU.createAndThrow();
            }
        }
    }

    public FbJsonField(Field field, Method method) {
        this.A00 = field;
        this.A01 = method;
    }

    public static FbJsonField jsonField(Field field) {
        return jsonField(field, (Class) null, (AbstractC64452vz) null);
    }

    public static FbJsonField jsonFieldWithCreator(Field field) {
        return new BeanJsonField(field, null);
    }

    public abstract void deserialize(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv);

    public static FbJsonField jsonField(Method method) {
        return jsonField(method, (Class) null, (AbstractC64452vz) null);
    }

    public static FbJsonField jsonField(Field field, AbstractC64452vz abstractC64452vz) {
        return jsonField(field, (Class) null, abstractC64452vz);
    }

    public static FbJsonField jsonField(Method method, Class cls, AbstractC64452vz abstractC64452vz) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        if (parameterTypes.length == 1) {
            Class<?> cls2 = parameterTypes[0];
            if (cls2 == String.class) {
                return new StringJsonField(null, method);
            }
            if (cls2 == Integer.TYPE) {
                return new IntJsonField(null, method);
            }
            if (cls2 == Long.TYPE) {
                return new LongJsonField(null, method);
            }
            if (cls2 == Boolean.TYPE) {
                return new BoolJsonField(null, method);
            }
            if (cls2 == Float.TYPE) {
                return new FloatJsonField(null, method);
            }
            if (cls2 == Double.TYPE) {
                return new DoubleJsonField(null, method);
            }
            if (cls2 == ImmutableList.class) {
                ImmutableListJsonField immutableListJsonField = new ImmutableListJsonField(null, method);
                immutableListJsonField.A01 = cls;
                immutableListJsonField.A00 = abstractC64452vz;
                return immutableListJsonField;
            }
            if (cls2 != List.class && cls2 != ArrayList.class) {
                return new BeanJsonField(null, method);
            }
            ListJsonField listJsonField = new ListJsonField(null, method);
            listJsonField.A01 = cls;
            listJsonField.A00 = abstractC64452vz;
            return listJsonField;
        }
        throw AnonymousClass001.A0T(AbstractC10760Rg.A0k("Invalid setter type ", method.getName(), " Only setter with on input parameter is supported."));
    }

    public static FbJsonField jsonField(Field field, Class cls, AbstractC64452vz abstractC64452vz) {
        Class<?> type = field.getType();
        if (type == String.class) {
            return new StringJsonField(field, null);
        }
        if (type == Integer.TYPE) {
            return new IntJsonField(field, null);
        }
        if (type == Long.TYPE) {
            return new LongJsonField(field, null);
        }
        if (type == Boolean.TYPE) {
            return new BoolJsonField(field, null);
        }
        if (type == Float.TYPE) {
            return new FloatJsonField(field, null);
        }
        if (type == Double.TYPE) {
            return new DoubleJsonField(field, null);
        }
        if (type == ImmutableList.class) {
            ImmutableListJsonField immutableListJsonField = new ImmutableListJsonField(field, null);
            immutableListJsonField.A01 = cls;
            immutableListJsonField.A00 = abstractC64452vz;
            return immutableListJsonField;
        }
        if (type != List.class && type != ArrayList.class) {
            return new BeanJsonField(field, null);
        }
        ListJsonField listJsonField = new ListJsonField(field, null);
        listJsonField.A01 = cls;
        listJsonField.A00 = abstractC64452vz;
        return listJsonField;
    }

    public static FbJsonField jsonField(Field field, Class cls) {
        return jsonField(field, cls, (AbstractC64452vz) null);
    }

    public static FbJsonField jsonField(Method method, AbstractC64452vz abstractC64452vz) {
        return jsonField(method, (Class) null, abstractC64452vz);
    }

    public static FbJsonField jsonField(Method method, Class cls) {
        return jsonField(method, cls, (AbstractC64452vz) null);
    }
}
