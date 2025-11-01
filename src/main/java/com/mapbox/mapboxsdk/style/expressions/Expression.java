package com.mapbox.mapboxsdk.style.expressions;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.mapbox.mapboxsdk.style.layers.Property;
import com.mapbox.mapboxsdk.style.layers.PropertyValue;
import com.mapbox.mapboxsdk.utils.ColorUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC50867Og2;
import p000X.AnonymousClass001;
import p000X.C179858ct;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;

/* loaded from: classes10.dex */
public class Expression {
    public final Expression[] arguments;
    public final String operator;

    /* loaded from: classes11.dex */
    public class Array {
    }

    public class ExpressionLiteral extends Expression implements ValueExpression {
        public Object literal;

        public ExpressionLiteral(Object obj) {
            if (obj instanceof String) {
                obj = unwrapStringLiteral((String) obj);
            } else if (obj instanceof Number) {
                obj = Float.valueOf(C18N.A00(obj));
            }
            this.literal = obj;
        }

        public static String unwrapStringLiteral(String str) {
            int length = str.length();
            if (length > 1 && str.charAt(0) == '\"') {
                int i = length - 1;
                if (str.charAt(i) == '\"') {
                    return str.substring(1, i);
                }
            }
            return str;
        }

        @Override // com.mapbox.mapboxsdk.style.expressions.Expression
        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
                    return false;
                }
                Object obj2 = this.literal;
                Object obj3 = ((ExpressionLiteral) obj).literal;
                if (obj2 != null) {
                    return obj2.equals(obj3);
                }
                if (obj3 != null) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.mapbox.mapboxsdk.style.expressions.Expression
        public int hashCode() {
            return (super.hashCode() * 31) + AnonymousClass001.A03(this.literal);
        }

        @Override // com.mapbox.mapboxsdk.style.expressions.Expression
        public Object[] toArray() {
            return new Object[]{"literal", this.literal};
        }

        @Override // com.mapbox.mapboxsdk.style.expressions.Expression
        public String toString() {
            Object obj = this.literal;
            if (!(obj instanceof String)) {
                return obj.toString();
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("\"");
            sbA0k.append(obj);
            return AnonymousClass001.A0e("\"", sbA0k);
        }

        @Override // com.mapbox.mapboxsdk.style.expressions.Expression.ValueExpression
        public Object toValue() {
            Object obj = this.literal;
            if (obj instanceof PropertyValue) {
                throw AnonymousClass001.A0L("PropertyValue are not allowed as an expression literal, use value instead.");
            }
            return obj instanceof ExpressionLiteral ? ((ExpressionLiteral) obj).toValue() : obj;
        }
    }

    public class ExpressionLiteralArray extends ExpressionLiteral {
        public ExpressionLiteralArray(Object[] objArr) {
            super(objArr);
        }

        @Override // com.mapbox.mapboxsdk.style.expressions.Expression.ExpressionLiteral, com.mapbox.mapboxsdk.style.expressions.Expression
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return Arrays.equals((Object[]) this.literal, (Object[]) ((ExpressionLiteral) obj).literal);
        }

        @Override // com.mapbox.mapboxsdk.style.expressions.Expression.ExpressionLiteral, com.mapbox.mapboxsdk.style.expressions.Expression
        public String toString() {
            Object[] objArr = (Object[]) this.literal;
            StringBuilder sbA0o = AnonymousClass001.A0o("[");
            int i = 0;
            while (true) {
                int length = objArr.length;
                if (i >= length) {
                    return AnonymousClass001.A0e("]", sbA0o);
                }
                Object obj = objArr[i];
                if (obj instanceof String) {
                    sbA0o.append("\"");
                    sbA0o.append(obj);
                    sbA0o.append("\"");
                } else {
                    sbA0o.append(obj);
                }
                if (i != length - 1) {
                    AnonymousClass001.A1G(sbA0o);
                }
                i++;
            }
        }
    }

    public class ExpressionMap extends Expression implements ValueExpression {
        public Map map;

        public ExpressionMap(Map map) {
            this.map = map;
        }

        @Override // com.mapbox.mapboxsdk.style.expressions.Expression
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass() && super.equals(obj)) {
                return this.map.equals(((ExpressionMap) obj).map);
            }
            return false;
        }

        @Override // com.mapbox.mapboxsdk.style.expressions.Expression
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            Map map = this.map;
            return iHashCode + (map == null ? 0 : map.hashCode());
        }

        @Override // com.mapbox.mapboxsdk.style.expressions.Expression
        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("{");
            Iterator itA0v = C18O.A0v(this.map);
            while (itA0v.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0v);
                sbA0k.append("\"");
                sbA0k.append(strA0h);
                sbA0k.append("\": ");
                AbstractC50864Ofz.A1T(sbA0k, this.map.get(strA0h));
            }
            if (this.map.size() > 0) {
                sbA0k.delete(sbA0k.length() - 2, sbA0k.length());
            }
            return C18O.A0n(sbA0k);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.mapbox.mapboxsdk.style.expressions.Expression.ValueExpression
        public Object toValue() {
            HashMap mapA0w = AnonymousClass001.A0w();
            Iterator itA0v = C18O.A0v(this.map);
            while (itA0v.hasNext()) {
                Object next = itA0v.next();
                Expression expression = (Expression) this.map.get(next);
                if (expression instanceof ValueExpression) {
                    mapA0w.put(next, ((ValueExpression) expression).toValue());
                } else {
                    mapA0w.put(next, expression.toArray());
                }
            }
            return mapA0w;
        }
    }

    public class FormatEntry {
        public FormatOption[] options;
        public Expression text;

        public FormatEntry(Expression expression, FormatOption[] formatOptionArr) {
            this.text = expression;
            this.options = formatOptionArr;
        }
    }

    public class Interpolator extends Expression {
        public Interpolator(String str, Expression... expressionArr) {
            super(str, expressionArr);
        }
    }

    public class Stop {
        public Object output;
        public Object value;

        public Stop(Object obj, Object obj2) {
            this.value = obj;
            this.output = obj2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static Expression[] toExpressionArray(Stop... stopArr) {
            int length = stopArr.length;
            Expression[] expressionArr = new Expression[length * 2];
            for (int i = 0; i < length; i++) {
                Stop stop = stopArr[i];
                Object objLiteral = stop.value;
                Object objLiteral2 = stop.output;
                if (!(objLiteral instanceof Expression)) {
                    objLiteral = Expression.literal(objLiteral);
                }
                if (!(objLiteral2 instanceof Expression)) {
                    objLiteral2 = Expression.literal(objLiteral2);
                }
                int i2 = i * 2;
                expressionArr[i2] = objLiteral;
                expressionArr[i2 + 1] = objLiteral2;
            }
            return expressionArr;
        }
    }

    public interface ValueExpression {
        Object toValue();
    }

    public Expression(String str, Expression... expressionArr) {
        this.operator = str;
        this.arguments = expressionArr;
    }

    public static Expression abs(Expression expression) {
        return AbstractC50865Og0.A0a("abs", new Expression[]{expression});
    }

    public static Expression acos(Expression expression) {
        return AbstractC50865Og0.A0a("acos", new Expression[]{expression});
    }

    public static Expression all(Expression... expressionArr) {
        return AbstractC50865Og0.A0a("all", expressionArr);
    }

    public static Expression any(Expression... expressionArr) {
        return AbstractC50865Og0.A0a("any", expressionArr);
    }

    public static Expression array(Expression expression) {
        return AbstractC50865Og0.A0a("array", new Expression[]{expression});
    }

    public static Expression asin(Expression expression) {
        return AbstractC50865Og0.A0a("asin", new Expression[]{expression});
    }

    /* renamed from: at */
    public static Expression m440at(Expression expression, Expression expression2) {
        return AbstractC50865Og0.A0a("at", new Expression[]{expression, expression2});
    }

    public static Expression atan(Expression expression) {
        return AbstractC50865Og0.A0a("atan", new Expression[]{expression});
    }

    public static Expression bool(Expression... expressionArr) {
        return AbstractC50865Og0.A0a("boolean", expressionArr);
    }

    public static Expression ceil(Expression expression) {
        return AbstractC50865Og0.A0a("ceil", new Expression[]{expression});
    }

    public static Expression coalesce(Expression... expressionArr) {
        return AbstractC50865Og0.A0a("coalesce", expressionArr);
    }

    public static Expression collator(boolean z, boolean z2) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("case-sensitive", AbstractC50865Og0.A0Z(Boolean.valueOf(z)));
        return AbstractC50867Og2.A0S("diacritic-sensitive", AbstractC50865Og0.A0Z(Boolean.valueOf(z2)), mapA0w);
    }

    public static Expression color(int i) {
        float[] fArrColorToRgbaArray = ColorUtils.colorToRgbaArray(i);
        return rgba(Float.valueOf(fArrColorToRgbaArray[0]), Float.valueOf(fArrColorToRgbaArray[1]), Float.valueOf(fArrColorToRgbaArray[2]), Float.valueOf(fArrColorToRgbaArray[3]));
    }

    public static Expression concat(String... strArr) {
        int length = strArr.length;
        Expression[] expressionArr = new Expression[length];
        for (int i = 0; i < length; i++) {
            expressionArr[i] = AbstractC50865Og0.A0Z(strArr[i]);
        }
        return AbstractC50865Og0.A0a("concat", expressionArr);
    }

    public static Expression cos(Number number) {
        return AbstractC50865Og0.A0a("cos", new Expression[]{AbstractC50865Og0.A0Z(number)});
    }

    public static Interpolator cubicBezier(Number number, Number number2, Number number3, Number number4) {
        return cubicBezier(AbstractC50865Og0.A0Z(number), AbstractC50865Og0.A0Z(number2), AbstractC50865Og0.A0Z(number3), AbstractC50865Og0.A0Z(number4));
    }

    public static Expression division(Number number, Number number2) {
        return division(AbstractC50865Og0.A0Z(number), AbstractC50865Og0.A0Z(number2));
    }

    public static Expression downcase(Expression expression) {
        return AbstractC50865Og0.A0a("downcase", new Expression[]{expression});
    }

    /* renamed from: e */
    public static Expression m442e() {
        return AbstractC50865Og0.A0a("e", new Expression[0]);
    }

    /* renamed from: eq */
    public static Expression m445eq(Expression expression, Number number) {
        return m443eq(expression, AbstractC50865Og0.A0Z(number));
    }

    public static Interpolator exponential(Expression expression) {
        return new Interpolator("exponential", expression);
    }

    public static Expression floor(Expression expression) {
        return AbstractC50865Og0.A0a("floor", new Expression[]{expression});
    }

    public static Expression format(FormatEntry... formatEntryArr) {
        Expression[] expressionArr = new Expression[formatEntryArr.length * 2];
        int i = 0;
        for (FormatEntry formatEntry : formatEntryArr) {
            int i2 = i + 1;
            expressionArr[i] = formatEntry.text;
            HashMap mapA0w = AnonymousClass001.A0w();
            FormatOption[] formatOptionArr = formatEntry.options;
            if (formatOptionArr != null) {
                for (FormatOption formatOption : formatOptionArr) {
                    mapA0w.put(formatOption.type, formatOption.value);
                }
            }
            i = i2 + 1;
            expressionArr[i2] = new ExpressionMap(mapA0w);
        }
        return AbstractC50865Og0.A0a("format", expressionArr);
    }

    public static FormatEntry formatEntry(String str) {
        return new FormatEntry(AbstractC50865Og0.A0Z(str), null);
    }

    public static Expression geometryType() {
        return AbstractC50865Og0.A0a("geometry-type", new Expression[0]);
    }

    public static Expression get(Expression expression) {
        return AbstractC50865Og0.A0a("get", new Expression[]{expression});
    }

    /* renamed from: gt */
    public static Expression m451gt(Expression expression, Number number) {
        return AbstractC50865Og0.A0a(">", AbstractC50866Og1.A1b(expression, number));
    }

    public static Expression gte(Expression expression, Number number) {
        return AbstractC50865Og0.A0a(">=", AbstractC50866Og1.A1b(expression, number));
    }

    public static Expression has(Expression expression) {
        return AbstractC50865Og0.A0a("has", new Expression[]{expression});
    }

    public static Expression heatmapDensity() {
        return AbstractC50865Og0.A0a("heatmap-density", new Expression[0]);
    }

    /* renamed from: id */
    public static Expression m454id() {
        return AbstractC50865Og0.A0a("id", new Expression[0]);
    }

    public static Expression interpolate(Interpolator interpolator, Expression expression, Expression... expressionArr) {
        return AbstractC50865Og0.A0a("interpolate", join(new Expression[]{interpolator, expression}, expressionArr));
    }

    public static Expression isSupportedScript(String str) {
        return AbstractC50865Og0.A0a("is-supported-script", new Expression[]{AbstractC50865Og0.A0Z(str)});
    }

    public static Expression[] join(Expression[] expressionArr, Expression[] expressionArr2) {
        int length = expressionArr.length;
        int length2 = expressionArr2.length;
        Expression[] expressionArr3 = new Expression[length + length2];
        System.arraycopy(expressionArr, 0, expressionArr3, 0, length);
        System.arraycopy(expressionArr2, 0, expressionArr3, length, length2);
        return expressionArr3;
    }

    public static Expression length(Expression expression) {
        return AbstractC50865Og0.A0a("length", new Expression[]{expression});
    }

    public static Expression let(Expression... expressionArr) {
        return AbstractC50865Og0.A0a("let", expressionArr);
    }

    public static Expression lineProgress() {
        return AbstractC50865Og0.A0a("line-progress", new Expression[0]);
    }

    public static Interpolator linear() {
        return new Interpolator(Property.RASTER_RESAMPLING_LINEAR, new Expression[0]);
    }

    public static Expression literal(Object obj) {
        if (obj.getClass().isArray()) {
            return literal(toObjectArray(obj));
        }
        if (obj instanceof Expression) {
            throw AnonymousClass001.A0T("Can't convert an expression to a literal");
        }
        return AbstractC50865Og0.A0Z(obj);
    }

    /* renamed from: ln */
    public static Expression m455ln(Expression expression) {
        return AbstractC50865Og0.A0a("ln", new Expression[]{expression});
    }

    public static Expression ln2() {
        return AbstractC50865Og0.A0a("ln2", new Expression[0]);
    }

    public static Expression log10(Expression expression) {
        return AbstractC50865Og0.A0a("log10", new Expression[]{expression});
    }

    public static Expression log2(Expression expression) {
        return AbstractC50865Og0.A0a("log2", new Expression[]{expression});
    }

    /* renamed from: lt */
    public static Expression m459lt(Expression expression, Number number) {
        return AbstractC50865Og0.A0a("<", AbstractC50866Og1.A1b(expression, number));
    }

    public static Expression lte(Expression expression, Number number) {
        return AbstractC50865Og0.A0a("<=", AbstractC50866Og1.A1b(expression, number));
    }

    public static Expression match(Expression... expressionArr) {
        return AbstractC50865Og0.A0a("match", expressionArr);
    }

    public static Expression max(Number... numberArr) {
        int length = numberArr.length;
        Expression[] expressionArr = new Expression[length];
        for (int i = 0; i < length; i++) {
            expressionArr[i] = AbstractC50865Og0.A0Z(numberArr[i]);
        }
        return AbstractC50865Og0.A0a("max", expressionArr);
    }

    public static Expression min(Number... numberArr) {
        int length = numberArr.length;
        Expression[] expressionArr = new Expression[length];
        for (int i = 0; i < length; i++) {
            expressionArr[i] = AbstractC50865Og0.A0Z(numberArr[i]);
        }
        return AbstractC50865Og0.A0a("min", expressionArr);
    }

    public static Expression mod(Number number, Number number2) {
        return mod(AbstractC50865Og0.A0Z(number), AbstractC50865Og0.A0Z(number2));
    }

    public static Expression neq(Expression expression, Number number) {
        return AbstractC50865Og0.A0a("!=", AbstractC50866Og1.A1b(expression, number));
    }

    public static Expression not(boolean z) {
        return not(AbstractC50865Og0.A0Z(Boolean.valueOf(z)));
    }

    public static Expression number(Expression... expressionArr) {
        return AbstractC50865Og0.A0a("number", expressionArr);
    }

    public static Expression object(Expression expression) {
        return AbstractC50865Og0.A0a("object", new Expression[]{expression});
    }

    /* renamed from: pi */
    public static Expression m462pi() {
        return AbstractC50865Og0.A0a("pi", new Expression[0]);
    }

    public static Expression pow(Number number, Number number2) {
        return pow(AbstractC50865Og0.A0Z(number), AbstractC50865Og0.A0Z(number2));
    }

    public static Expression product(Number... numberArr) {
        int length = numberArr.length;
        Expression[] expressionArr = new Expression[length];
        for (int i = 0; i < length; i++) {
            expressionArr[i] = AbstractC50865Og0.A0Z(numberArr[i]);
        }
        return AbstractC50865Og0.A0a("*", expressionArr);
    }

    public static Expression properties() {
        return AbstractC50865Og0.A0a("properties", new Expression[0]);
    }

    public static Expression raw(String str) {
        return Converter.convert(str);
    }

    public static Expression resolvedLocale(Expression expression) {
        return AbstractC50865Og0.A0a("resolved-locale", new Expression[]{expression});
    }

    public static Expression rgb(Number number, Number number2, Number number3) {
        return rgb(AbstractC50865Og0.A0Z(number), AbstractC50865Og0.A0Z(number2), AbstractC50865Og0.A0Z(number3));
    }

    public static Expression rgba(Number number, Number number2, Number number3, Number number4) {
        return rgba(AbstractC50865Og0.A0Z(number), AbstractC50865Og0.A0Z(number2), AbstractC50865Og0.A0Z(number3), AbstractC50865Og0.A0Z(number4));
    }

    public static Expression round(Expression expression) {
        return AbstractC50865Og0.A0a("round", new Expression[]{expression});
    }

    public static Expression sin(Expression expression) {
        return AbstractC50865Og0.A0a("sin", new Expression[]{expression});
    }

    public static Expression sqrt(Expression expression) {
        return AbstractC50865Og0.A0a("sqrt", new Expression[]{expression});
    }

    public static Expression step(Number number, Number number2, Stop... stopArr) {
        return step(AbstractC50865Og0.A0Z(number), AbstractC50865Og0.A0Z(number2), Stop.toExpressionArray(stopArr));
    }

    public static Stop stop(Object obj, Object obj2) {
        return new Stop(obj, obj2);
    }

    public static Expression string(Expression... expressionArr) {
        return AbstractC50865Og0.A0a("string", expressionArr);
    }

    public static Expression subtract(Expression expression) {
        return AbstractC50865Og0.A0a("-", new Expression[]{expression});
    }

    public static Expression sum(Number... numberArr) {
        int length = numberArr.length;
        Expression[] expressionArr = new Expression[length];
        for (int i = 0; i < length; i++) {
            expressionArr[i] = AbstractC50865Og0.A0Z(numberArr[i]);
        }
        return AbstractC50865Og0.A0a("+", expressionArr);
    }

    public static Expression switchCase(Expression... expressionArr) {
        return AbstractC50865Og0.A0a("case", expressionArr);
    }

    public static Expression tan(Number number) {
        return AbstractC50865Og0.A0a("tan", new Expression[]{AbstractC50865Og0.A0Z(number)});
    }

    public static Expression toBool(Expression expression) {
        return AbstractC50865Og0.A0a("to-boolean", new Expression[]{expression});
    }

    public static Expression toColor(Expression expression) {
        return AbstractC50865Og0.A0a("to-color", new Expression[]{expression});
    }

    public static Expression toNumber(Expression expression) {
        return AbstractC50865Og0.A0a("to-number", new Expression[]{expression});
    }

    public static Object[] toObjectArray(Object obj) {
        int length = java.lang.reflect.Array.getLength(obj);
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            objArr[i] = java.lang.reflect.Array.get(obj, i);
        }
        return objArr;
    }

    public static Expression toRgba(Expression expression) {
        return AbstractC50865Og0.A0a("to-rgba", new Expression[]{expression});
    }

    public static Expression toString(Expression expression) {
        return AbstractC50865Og0.A0a("to-string", new Expression[]{expression});
    }

    public static Expression typeOf(Expression expression) {
        return AbstractC50865Og0.A0a("typeof", new Expression[]{expression});
    }

    public static Expression upcase(Expression expression) {
        return AbstractC50865Og0.A0a("upcase", new Expression[]{expression});
    }

    public static Expression var(Expression expression) {
        return AbstractC50865Og0.A0a("var", new Expression[]{expression});
    }

    public static Expression zoom() {
        return AbstractC50865Og0.A0a("zoom", new Expression[0]);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Expression)) {
            return false;
        }
        Expression expression = (Expression) obj;
        String str = this.operator;
        String str2 = expression.operator;
        if (str != null) {
            if (!str.equals(str2)) {
                return false;
            }
        } else if (str2 != null) {
            return false;
        }
        return Arrays.deepEquals(this.arguments, expression.arguments);
    }

    public int hashCode() {
        return (C18P.A06(this.operator) * 31) + Arrays.hashCode(this.arguments);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object[] toArray() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(this.operator);
        Expression[] expressionArr = this.arguments;
        if (expressionArr != 0) {
            for (ExpressionLiteralArray expressionLiteralArray : expressionArr) {
                if (expressionLiteralArray instanceof ValueExpression) {
                    arrayListA0t.add(expressionLiteralArray.toValue());
                } else {
                    arrayListA0t.add(expressionLiteralArray.toArray());
                }
            }
        }
        return arrayListA0t.toArray();
    }

    public final class Converter {
        public static final Gson gson = new Gson();

        public static Expression convert(JsonArray jsonArray) {
            Object objConvert;
            if (jsonArray.elements.size() == 0) {
                throw AnonymousClass001.A0L("Can't convert empty jsonArray expressions");
            }
            String asString = jsonArray.get(0).getAsString();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (int i = 1; i < jsonArray.elements.size(); i++) {
                JsonElement jsonElement = jsonArray.get(i);
                if (asString.equals("literal") && (jsonElement instanceof JsonArray)) {
                    JsonArray jsonArray2 = (JsonArray) jsonElement;
                    Object[] objArr = new Object[jsonArray2.elements.size()];
                    for (int i2 = 0; i2 < jsonArray2.elements.size(); i2++) {
                        JsonElement jsonElement2 = jsonArray2.get(i2);
                        if (!(jsonElement2 instanceof JsonPrimitive)) {
                            throw AnonymousClass001.A0L("Nested literal arrays are not supported.");
                        }
                        objArr[i2] = convertToValue((JsonPrimitive) jsonElement2);
                    }
                    objConvert = new ExpressionLiteralArray((Object) objArr);
                } else {
                    objConvert = convert(jsonElement);
                }
                arrayListA0t.add(objConvert);
            }
            return AbstractC50865Og0.A0a(asString, (Expression[]) arrayListA0t.toArray(new Expression[arrayListA0t.size()]));
        }

        public static Object convertToValue(JsonPrimitive jsonPrimitive) {
            Object obj = jsonPrimitive.value;
            if (obj instanceof Boolean) {
                return Boolean.valueOf(jsonPrimitive.getAsBoolean());
            }
            if (obj instanceof Number) {
                return Float.valueOf(jsonPrimitive.getAsFloat());
            }
            if (obj instanceof String) {
                return jsonPrimitive.getAsString();
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1D(jsonPrimitive, "Unsupported literal expression conversion for ", sbA0k);
            throw AnonymousClass001.A0T(sbA0k.toString());
        }

        public static Expression convert(String str) {
            return convert((JsonArray) gson.A06(str, JsonArray.class));
        }

        public static Expression convert(JsonElement jsonElement) {
            if (jsonElement instanceof JsonArray) {
                return convert((JsonArray) jsonElement);
            }
            if (jsonElement instanceof JsonPrimitive) {
                return AbstractC50865Og0.A0Z(convertToValue((JsonPrimitive) jsonElement));
            }
            if (jsonElement instanceof C179858ct) {
                return AbstractC50865Og0.A0Z("");
            }
            if (jsonElement instanceof JsonObject) {
                HashMap mapA0w = AnonymousClass001.A0w();
                JsonObject jsonObject = (JsonObject) jsonElement;
                Iterator it = jsonObject.keySet().iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    mapA0w.put(strA0h, convert(jsonObject.get(strA0h)));
                }
                return new ExpressionMap(mapA0w);
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1D(jsonElement, "Unsupported expression conversion for ", sbA0k);
            throw AnonymousClass001.A0T(sbA0k.toString());
        }

        public static Expression convert(JsonPrimitive jsonPrimitive) {
            return AbstractC50865Og0.A0Z(convertToValue(jsonPrimitive));
        }
    }

    public class FormatOption {
        public String type;
        public Expression value;

        public FormatOption(String str, Expression expression) {
            this.type = str;
            this.value = expression;
        }

        public static FormatOption formatFontScale(double d) {
            return new FormatOption("font-scale", AbstractC50865Og0.A0Z(Double.valueOf(d)));
        }

        public static FormatOption formatTextColor(int i) {
            return new FormatOption("text-color", Expression.color(i));
        }

        public static FormatOption formatTextFont(String[] strArr) {
            return new FormatOption("text-font", Expression.literal((Object[]) strArr));
        }

        public static FormatOption formatFontScale(Expression expression) {
            return new FormatOption("font-scale", expression);
        }

        public static FormatOption formatTextColor(Expression expression) {
            return new FormatOption("text-color", expression);
        }

        public static FormatOption formatTextFont(Expression expression) {
            return new FormatOption("text-font", expression);
        }
    }

    public Expression() {
        this.operator = null;
        this.arguments = null;
    }

    public static Expression abs(Number number) {
        return abs(AbstractC50865Og0.A0Z(number));
    }

    public static Expression acos(Number number) {
        return acos(AbstractC50865Og0.A0Z(number));
    }

    public static Expression asin(Number number) {
        return asin(AbstractC50865Og0.A0Z(number));
    }

    /* renamed from: at */
    public static Expression m441at(Number number, Expression expression) {
        return m440at(AbstractC50865Og0.A0Z(number), expression);
    }

    public static Expression atan(Number number) {
        return atan(AbstractC50865Og0.A0Z(number));
    }

    public static Expression ceil(Number number) {
        return ceil(AbstractC50865Og0.A0Z(number));
    }

    public static Expression collator(boolean z, boolean z2, Locale locale) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("case-sensitive", AbstractC50865Og0.A0Z(Boolean.valueOf(z)));
        mapA0w.put("diacritic-sensitive", AbstractC50865Og0.A0Z(Boolean.valueOf(z2)));
        StringBuilder sbA0k = AnonymousClass001.A0k();
        String language = locale.getLanguage();
        if (language != null && !language.isEmpty()) {
            sbA0k.append(language);
        }
        String country = locale.getCountry();
        if (country != null && !country.isEmpty()) {
            sbA0k.append("-");
            sbA0k.append(country);
        }
        return AbstractC50867Og2.A0S("locale", AbstractC50865Og0.A0Z(sbA0k.toString()), mapA0w);
    }

    public static Expression concat(Expression... expressionArr) {
        return AbstractC50865Og0.A0a("concat", expressionArr);
    }

    public static Expression cos(Expression expression) {
        return AbstractC50865Og0.A0a("cos", new Expression[]{expression});
    }

    public static Interpolator cubicBezier(Expression expression, Expression expression2, Expression expression3, Expression expression4) {
        return new Interpolator("cubic-bezier", expression, expression2, expression3, expression4);
    }

    public static Expression division(Expression expression, Expression expression2) {
        return AbstractC50865Og0.A0a("/", new Expression[]{expression, expression2});
    }

    public static Expression downcase(String str) {
        return downcase(AbstractC50865Og0.A0Z(str));
    }

    /* renamed from: eq */
    public static Expression m444eq(Expression expression, Expression expression2, Expression expression3) {
        return AbstractC50865Og0.A0a("==", new Expression[]{expression, expression2, expression3});
    }

    public static Interpolator exponential(Number number) {
        return exponential(AbstractC50865Og0.A0Z(number));
    }

    public static Expression floor(Number number) {
        return floor(AbstractC50865Og0.A0Z(number));
    }

    public static FormatEntry formatEntry(Expression expression, FormatOption... formatOptionArr) {
        return new FormatEntry(expression, formatOptionArr);
    }

    public static Expression get(String str, Expression expression) {
        return get(AbstractC50865Og0.A0Z(str), expression);
    }

    /* renamed from: gt */
    public static Expression m453gt(Expression expression, String str, Expression expression2) {
        return AbstractC50865Og0.A0a(">", new Expression[]{expression, AbstractC50865Og0.A0Z(str), expression2});
    }

    public static Expression gte(Expression expression, String str, Expression expression2) {
        return AbstractC50865Og0.A0a(">=", new Expression[]{expression, AbstractC50865Og0.A0Z(str), expression2});
    }

    public static Expression has(String str, Expression expression) {
        return has(AbstractC50865Og0.A0Z(str), expression);
    }

    public static Expression interpolate(Interpolator interpolator, Expression expression, Stop... stopArr) {
        return interpolate(interpolator, expression, Stop.toExpressionArray(stopArr));
    }

    public static Expression isSupportedScript(Expression expression) {
        return AbstractC50865Og0.A0a("is-supported-script", new Expression[]{expression});
    }

    public static Expression length(String str) {
        return length(AbstractC50865Og0.A0Z(str));
    }

    public static Expression literal(Number number) {
        return AbstractC50865Og0.A0Z(number);
    }

    /* renamed from: ln */
    public static Expression m456ln(Number number) {
        return m455ln(AbstractC50865Og0.A0Z(number));
    }

    public static Expression log10(Number number) {
        return log10(AbstractC50865Og0.A0Z(number));
    }

    public static Expression log2(Number number) {
        return log2(AbstractC50865Og0.A0Z(number));
    }

    /* renamed from: lt */
    public static Expression m461lt(Expression expression, String str, Expression expression2) {
        return AbstractC50865Og0.A0a("<", new Expression[]{expression, AbstractC50865Og0.A0Z(str), expression2});
    }

    public static Expression lte(Expression expression, String str, Expression expression2) {
        return AbstractC50865Og0.A0a("<=", new Expression[]{expression, AbstractC50865Og0.A0Z(str), expression2});
    }

    public static Expression match(Expression expression, Expression expression2, Stop... stopArr) {
        return AbstractC50865Og0.A0a("match", join(join(new Expression[]{expression}, Stop.toExpressionArray(stopArr)), new Expression[]{expression2}));
    }

    public static Expression max(Expression... expressionArr) {
        return AbstractC50865Og0.A0a("max", expressionArr);
    }

    public static Expression min(Expression... expressionArr) {
        return AbstractC50865Og0.A0a("min", expressionArr);
    }

    public static Expression mod(Expression expression, Expression expression2) {
        return AbstractC50865Og0.A0a("%", new Expression[]{expression, expression2});
    }

    public static Expression neq(Expression expression, String str, Expression expression2) {
        return AbstractC50865Og0.A0a("!=", new Expression[]{expression, AbstractC50865Og0.A0Z(str), expression2});
    }

    public static Expression not(Expression expression) {
        return AbstractC50865Og0.A0a("!", new Expression[]{expression});
    }

    public static Expression pow(Expression expression, Expression expression2) {
        return AbstractC50865Og0.A0a("^", new Expression[]{expression, expression2});
    }

    public static Expression product(Expression... expressionArr) {
        return AbstractC50865Og0.A0a("*", expressionArr);
    }

    public static Expression rgb(Expression expression, Expression expression2, Expression expression3) {
        return AbstractC50865Og0.A0a("rgb", new Expression[]{expression, expression2, expression3});
    }

    public static Expression rgba(Expression expression, Expression expression2, Expression expression3, Expression expression4) {
        return AbstractC50865Og0.A0a("rgba", new Expression[]{expression, expression2, expression3, expression4});
    }

    public static Expression round(Number number) {
        return round(AbstractC50865Og0.A0Z(number));
    }

    public static Expression sin(Number number) {
        return sin(AbstractC50865Og0.A0Z(number));
    }

    public static Expression sqrt(Number number) {
        return sqrt(AbstractC50865Og0.A0Z(number));
    }

    public static Expression step(Expression expression, Number number, Stop... stopArr) {
        return step(expression, AbstractC50865Og0.A0Z(number), Stop.toExpressionArray(stopArr));
    }

    public static Expression subtract(Expression expression, Expression expression2) {
        return AbstractC50865Og0.A0a("-", new Expression[]{expression, expression2});
    }

    public static Expression sum(Expression... expressionArr) {
        return AbstractC50865Og0.A0a("+", expressionArr);
    }

    public static Expression tan(Expression expression) {
        return AbstractC50865Og0.A0a("tan", new Expression[]{expression});
    }

    public static Expression upcase(String str) {
        return upcase(AbstractC50865Og0.A0Z(str));
    }

    public static Expression var(String str) {
        return var(AbstractC50865Og0.A0Z(str));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[\"");
        sbA0k.append(this.operator);
        sbA0k.append("\"");
        Expression[] expressionArr = this.arguments;
        if (expressionArr != null) {
            for (Expression expression : expressionArr) {
                AnonymousClass001.A1G(sbA0k);
                AnonymousClass001.A1H(sbA0k, expression);
            }
        }
        return AnonymousClass001.A0e("]", sbA0k);
    }

    public static Expression collator(Expression expression, Expression expression2) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("case-sensitive", expression);
        return AbstractC50867Og2.A0S("diacritic-sensitive", expression2, mapA0w);
    }

    /* renamed from: eq */
    public static Expression m446eq(Expression expression, String str) {
        return m443eq(expression, AbstractC50865Og0.A0Z(str));
    }

    public static FormatEntry formatEntry(String str, FormatOption... formatOptionArr) {
        return new FormatEntry(AbstractC50865Og0.A0Z(str), formatOptionArr);
    }

    public static Expression get(Expression expression, Expression expression2) {
        return AbstractC50865Og0.A0a("get", new Expression[]{expression, expression2});
    }

    /* renamed from: gt */
    public static Expression m452gt(Expression expression, String str) {
        return AbstractC50865Og0.A0a(">", AbstractC50866Og1.A1b(expression, str));
    }

    public static Expression gte(Expression expression, String str) {
        return AbstractC50865Og0.A0a(">=", AbstractC50866Og1.A1b(expression, str));
    }

    public static Expression has(Expression expression, Expression expression2) {
        return AbstractC50865Og0.A0a("has", new Expression[]{expression, expression2});
    }

    public static Expression literal(Object[] objArr) {
        return AbstractC50865Og0.A0a("literal", new Expression[]{new ExpressionLiteralArray((Object) objArr)});
    }

    /* renamed from: lt */
    public static Expression m460lt(Expression expression, String str) {
        return AbstractC50865Og0.A0a("<", AbstractC50866Og1.A1b(expression, str));
    }

    public static Expression lte(Expression expression, String str) {
        return AbstractC50865Og0.A0a("<=", AbstractC50866Og1.A1b(expression, str));
    }

    public static Expression neq(Expression expression, String str) {
        return AbstractC50865Og0.A0a("!=", AbstractC50866Og1.A1b(expression, str));
    }

    public static Expression step(Expression expression, Number number, Expression... expressionArr) {
        return step(expression, AbstractC50865Og0.A0Z(number), expressionArr);
    }

    public static Expression subtract(Number number, Number number2) {
        return subtract(AbstractC50865Og0.A0Z(number), AbstractC50865Og0.A0Z(number2));
    }

    public static Expression collator(Expression expression, Expression expression2, Expression expression3) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("case-sensitive", expression);
        mapA0w.put("diacritic-sensitive", expression2);
        return AbstractC50867Og2.A0S("locale", expression3, mapA0w);
    }

    /* renamed from: eq */
    public static Expression m448eq(Expression expression, boolean z) {
        return m443eq(expression, AbstractC50865Og0.A0Z(Boolean.valueOf(z)));
    }

    public static FormatEntry formatEntry(Expression expression) {
        return new FormatEntry(expression, null);
    }

    public static Expression get(String str) {
        return get(AbstractC50865Og0.A0Z(str));
    }

    /* renamed from: gt */
    public static Expression m449gt(Expression expression, Expression expression2) {
        return AbstractC50865Og0.A0a(">", new Expression[]{expression, expression2});
    }

    public static Expression gte(Expression expression, Expression expression2) {
        return AbstractC50865Og0.A0a(">=", new Expression[]{expression, expression2});
    }

    public static Expression has(String str) {
        return has(AbstractC50865Og0.A0Z(str));
    }

    public static Expression literal(String str) {
        return AbstractC50865Og0.A0Z(str);
    }

    /* renamed from: lt */
    public static Expression m457lt(Expression expression, Expression expression2) {
        return AbstractC50865Og0.A0a("<", new Expression[]{expression, expression2});
    }

    public static Expression lte(Expression expression, Expression expression2) {
        return AbstractC50865Og0.A0a("<=", new Expression[]{expression, expression2});
    }

    public static Expression neq(Expression expression, boolean z) {
        return AbstractC50865Og0.A0a("!=", new Expression[]{expression, AbstractC50865Og0.A0Z(Boolean.valueOf(z))});
    }

    public static Expression step(Number number, Number number2, Expression... expressionArr) {
        return step(AbstractC50865Og0.A0Z(number), AbstractC50865Og0.A0Z(number2), expressionArr);
    }

    public static Expression subtract(Number number) {
        return subtract(AbstractC50865Og0.A0Z(number));
    }

    /* renamed from: eq */
    public static Expression m443eq(Expression expression, Expression expression2) {
        return AbstractC50865Og0.A0a("==", new Expression[]{expression, expression2});
    }

    /* renamed from: gt */
    public static Expression m450gt(Expression expression, Expression expression2, Expression expression3) {
        return AbstractC50865Og0.A0a(">", new Expression[]{expression, expression2, expression3});
    }

    public static Expression gte(Expression expression, Expression expression2, Expression expression3) {
        return AbstractC50865Og0.A0a(">=", new Expression[]{expression, expression2, expression3});
    }

    public static Expression literal(boolean z) {
        return AbstractC50865Og0.A0Z(Boolean.valueOf(z));
    }

    /* renamed from: lt */
    public static Expression m458lt(Expression expression, Expression expression2, Expression expression3) {
        return AbstractC50865Og0.A0a("<", new Expression[]{expression, expression2, expression3});
    }

    public static Expression lte(Expression expression, Expression expression2, Expression expression3) {
        return AbstractC50865Og0.A0a("<=", new Expression[]{expression, expression2, expression3});
    }

    public static Expression neq(Expression expression, Expression expression2) {
        return AbstractC50865Og0.A0a("!=", new Expression[]{expression, expression2});
    }

    public static Expression step(Number number, Expression expression, Expression... expressionArr) {
        return step(AbstractC50865Og0.A0Z(number), expression, expressionArr);
    }

    /* renamed from: eq */
    public static Expression m447eq(Expression expression, String str, Expression expression2) {
        return m444eq(expression, AbstractC50865Og0.A0Z(str), expression2);
    }

    public static Expression neq(Expression expression, Expression expression2, Expression expression3) {
        return AbstractC50865Og0.A0a("!=", new Expression[]{expression, expression2, expression3});
    }

    public static Expression step(Expression expression, Expression expression2, Expression... expressionArr) {
        return AbstractC50865Og0.A0a("step", join(new Expression[]{expression, expression2}, expressionArr));
    }

    public static Expression step(Number number, Expression expression, Stop... stopArr) {
        return step(AbstractC50865Og0.A0Z(number), expression, Stop.toExpressionArray(stopArr));
    }

    public static Expression step(Expression expression, Expression expression2, Stop... stopArr) {
        return step(expression, expression2, Stop.toExpressionArray(stopArr));
    }
}
